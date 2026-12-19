"""Tests for google_places.py. All places are fake and Google is never called."""
import httpx
import pytest

FULL_PLACE = {
    "id": "fake_full",
    "displayName": {"text": "Fake Museum", "languageCode": "en"},
    "formattedAddress": "1 Fake St",
    "rating": 4.5,
    "location": {"latitude": 32.0, "longitude": 34.8},
    "types": ["museum", "tourist_attraction"],
}
MINIMAL_PLACE = {"id": "fake_minimal", "displayName": {"text": "Fake Place"}}


@pytest.fixture
def google_places(monkeypatch):
    # The module needs a key at import time; a fake one is enough here.
    monkeypatch.setenv("GOOGLE_PLACES_API_KEY", "test-key")
    import google_places
    return google_places


def test_map_keeps_all_fields(google_places):
    a = google_places.map_google_place(FULL_PLACE)

    assert a.id == "fake_full"
    assert a.name == "Fake Museum"
    assert a.address == "1 Fake St"
    assert a.rating == 4.5
    assert (a.location.latitude, a.location.longitude) == (32.0, 34.8)
    assert a.types == ["museum", "tourist_attraction"]


def test_map_missing_fields_stay_unknown(google_places):
    a = google_places.map_google_place(MINIMAL_PLACE)

    assert a.address is None
    assert a.rating is None
    assert a.location is None
    assert a.types == []
    # Google does not give us these, so they must never be invented.
    assert a.price_ils is None
    assert a.visit_duration_min is None


def test_search_returns_attractions(google_places, monkeypatch):
    sent = {}

    def fake_post(url, headers, json, timeout):
        sent.update(headers=headers, body=json)
        return httpx.Response(200, json={"places": [FULL_PLACE, MINIMAL_PLACE]},
                              request=httpx.Request("POST", url))

    monkeypatch.setattr(google_places.httpx, "post", fake_post)
    results = google_places.search_places("museums in Nowhere")

    assert [a.id for a in results] == ["fake_full", "fake_minimal"]
    assert sent["body"]["textQuery"] == "museums in Nowhere"
    assert sent["body"]["pageSize"] <= 20
    requested = sent["headers"]["X-Goog-FieldMask"].split(",")
    assert {"places.rating", "places.location", "places.types"} <= set(requested)


def test_type_table_uses_only_known_categories(google_places):
    """A typo in the table would silently hide places, so check every value."""
    from ranking import STYLE_CATEGORIES
    used = set(google_places.GOOGLE_TYPE_TO_CATEGORY.values())

    assert used <= set().union(*STYLE_CATEGORIES.values())
    for style, categories in STYLE_CATEGORIES.items():
        assert used & categories, f"No Google type leads to {style.value}"


@pytest.mark.parametrize("types, expected", [
    (["museum", "establishment"], ["MUSEUM"]),
    (["establishment"], []),
    (["park", "garden"], ["PARK"]),                       # no duplicates
    (["art_museum", "museum"], ["ART", "MUSEUM"]),        # Google's order is kept
    ([], []),
])
def test_convert_categories(google_places, types, expected):
    assert google_places.convert_categories(types) == expected


def test_google_museum_passes_style_filter(google_places):
    from models import TripRequest, TripStyle
    from ranking import passes_hard_filters
    museum = google_places.map_google_place(FULL_PLACE)

    def request(style):
        return TripRequest(destination="Nowhere", duration_minutes=240, styles=[style])

    assert passes_hard_filters(museum, request(TripStyle.CULTURE))
    assert not passes_hard_filters(museum, request(TripStyle.WATER))
