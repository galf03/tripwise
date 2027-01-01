"""API tests for /health and /recommendations (needs fastapi + httpx).

Google is never called here: main.search_places is replaced by a fake that
returns the Jerusalem mock data (marked source="mock").
"""
import pytest

pytest.importorskip("fastapi")
from fastapi.testclient import TestClient  # noqa: E402

import main  # noqa: E402
from google_places import ProviderUnavailable  # noqa: E402
from main import app  # noqa: E402
from mock_data import load_mock_attractions  # noqa: E402

client = TestClient(app)


def test_health():
    response = client.get("/health")
    assert response.status_code == 200
    assert response.json() == {"status": "ok"}


def test_recommendations_returns_scored_results(monkeypatch):
    queries = []

    def fake_search_places(query):
        queries.append(query)
        return load_mock_attractions()

    monkeypatch.setattr(main, "search_places", fake_search_places)
    body = {
        "destination": "Jerusalem",
        "duration_minutes": 240,
        "styles": ["CULTURE"],
        "budget_per_person_ils": 60,
        "difficulty": "MEDIUM",
        "top_k": 3,
    }
    response = client.post("/recommendations", json=body)
    assert response.status_code == 200
    data = response.json()
    assert queries == ["museums and historical sites in Jerusalem"]
    assert data["data_source"] == "google"
    assert 1 <= len(data["results"]) <= 3
    for rec in data["results"]:
        assert 0 <= rec["score"] <= 1
        assert rec["reasons"]
        assert rec["attraction"]["source"] == "mock"


def test_one_search_per_style_and_no_duplicate_places(monkeypatch):
    mock = load_mock_attractions()
    queries = []

    def fake_search_places(query):
        queries.append(query)
        return mock  # every search finds the same places

    monkeypatch.setattr(main, "search_places", fake_search_places)
    body = {"destination": "Tel Aviv", "duration_minutes": 480,
            "styles": ["WATER", "CULTURE"], "top_k": 20}
    response = client.post("/recommendations", json=body)
    assert response.status_code == 200
    assert queries == ["beaches and lakes in Tel Aviv",
                       "museums and historical sites in Tel Aviv"]
    ids = [rec["attraction"]["id"] for rec in response.json()["results"]]
    assert len(ids) == len(set(ids))


def test_recommendations_provider_down_returns_503(monkeypatch):
    def fake_search_places(query):
        raise ProviderUnavailable("Missing GOOGLE_PLACES_API_KEY in .env")

    monkeypatch.setattr(main, "search_places", fake_search_places)
    body = {"destination": "Rome", "duration_minutes": 240, "styles": ["CULTURE"]}
    response = client.post("/recommendations", json=body)
    assert response.status_code == 503


@pytest.mark.parametrize("bad_body", [
    {},                                                         # missing fields
    {"destination": "J", "duration_minutes": 0, "styles": ["CULTURE"]},
    {"destination": "J", "duration_minutes": 120, "styles": []},
    {"destination": "J", "duration_minutes": 120, "styles": ["BEACH_PARTY"]},
])
def test_bad_input_returns_422(bad_body):
    assert client.post("/recommendations", json=bad_body).status_code == 422
