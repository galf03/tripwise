"""Unit tests for ranking.py (day 10). No server needed."""
import pytest

from mock_data import load_mock_attractions
from models import Attraction, Difficulty, TripRequest, TripStyle
from ranking import (
    MAX_PER_CATEGORY,
    passes_hard_filters,
    primary_category,
    recommend,
)


def make_request(**overrides) -> TripRequest:
    data = dict(
        destination="Jerusalem",
        duration_minutes=360,
        styles=[TripStyle.CULTURE],
        budget_per_person_ils=None,
        difficulty=Difficulty.HARD,
        top_k=5,
    )
    data.update(overrides)
    return TripRequest(**data)


def make_attraction(**overrides) -> Attraction:
    data = dict(id="x", name="X", categories=["MUSEUM"], rating=4.5,
                visit_duration_min=60, price_ils=50, difficulty=Difficulty.EASY)
    data.update(overrides)
    return Attraction(**data)


ALL = load_mock_attractions()


# --- 10.1 Hard filters ---------------------------------------------------

def test_low_budget_filters_expensive_place():
    expensive = make_attraction(price_ils=250)
    assert not passes_hard_filters(expensive, make_request(budget_per_person_ils=50))
    assert passes_hard_filters(expensive, make_request(budget_per_person_ils=300))


def test_low_budget_never_returns_expensive_results():
    req = make_request(styles=[TripStyle.FOOD_WINE], budget_per_person_ils=60)
    results = recommend(ALL, req)
    assert results, "expected at least one cheap food place"
    assert all(r.attraction.price_ils is None or r.attraction.price_ils <= 60
               for r in results)
    assert "mock_machneyuda_restaurant" not in {r.attraction.id for r in results}


def test_style_filter():
    park = make_attraction(categories=["PARK"])
    assert not passes_hard_filters(park, make_request(styles=[TripStyle.CULTURE]))
    assert passes_hard_filters(park, make_request(styles=[TripStyle.RELAX]))
    assert passes_hard_filters(park, make_request(styles=[TripStyle.SURPRISE]))


def test_difficulty_filter():
    hard = make_attraction(difficulty=Difficulty.HARD)
    assert not passes_hard_filters(hard, make_request(difficulty=Difficulty.EASY))
    assert passes_hard_filters(hard, make_request(difficulty=Difficulty.HARD))


def test_visit_longer_than_trip_is_filtered():
    long_visit = make_attraction(visit_duration_min=180)
    assert not passes_hard_filters(long_visit, make_request(duration_minutes=120))


def test_missing_fields_do_not_crash():
    unknown = make_attraction(categories=["ART"], rating=None, price_ils=None,
                              visit_duration_min=None, difficulty=None)
    results = recommend([unknown], make_request(budget_per_person_ils=10))
    assert len(results) == 1
    assert "Price unknown" in results[0].reasons


# --- 10.2 Score ----------------------------------------------------------

def test_every_result_has_score_between_0_and_1():
    for style in TripStyle:
        for rec in recommend(ALL, make_request(styles=[style], top_k=20)):
            assert 0.0 <= rec.score <= 1.0


def test_results_sorted_by_score():
    scores = [r.score for r in recommend(ALL, make_request(top_k=10))]
    assert scores == sorted(scores, reverse=True)


def test_better_rating_scores_higher_all_else_equal():
    good = make_attraction(id="good", name="Good", rating=4.9)
    bad = make_attraction(id="bad", name="Bad", rating=3.0)
    results = recommend([bad, good], make_request())
    assert [r.attraction.id for r in results] == ["good", "bad"]


def test_cheaper_scores_higher_all_else_equal():
    cheap = make_attraction(id="cheap", name="Cheap", price_ils=0)
    pricey = make_attraction(id="pricey", name="Pricey", price_ils=90)
    results = recommend([pricey, cheap], make_request(budget_per_person_ils=100))
    assert results[0].attraction.id == "cheap"


# --- 10.3 Reasons --------------------------------------------------------

def test_every_result_has_reasons():
    req = make_request(styles=[TripStyle.FOOD_WINE], budget_per_person_ils=100)
    results = recommend(ALL, req)
    assert results
    for rec in results:
        assert rec.reasons
        assert "Matches FOOD_WINE" in rec.reasons


# --- 10.4 Different profiles -> different top-3 --------------------------

def test_two_profiles_get_different_top3():
    foodie = make_request(styles=[TripStyle.FOOD_WINE], budget_per_person_ils=200,
                          difficulty=Difficulty.EASY)
    explorer = make_request(styles=[TripStyle.ADVENTURE, TripStyle.WATER],
                            budget_per_person_ils=50, difficulty=Difficulty.HARD)
    top_foodie = {r.attraction.id for r in recommend(ALL, foodie, k=3)}
    top_explorer = {r.attraction.id for r in recommend(ALL, explorer, k=3)}
    assert len(top_foodie) == 3 and len(top_explorer) == 3
    assert top_foodie != top_explorer


# --- 10.5 Diversity ------------------------------------------------------

@pytest.mark.parametrize("style", list(TripStyle))
def test_max_two_per_category(style):
    results = recommend(ALL, make_request(styles=[style], top_k=10))
    counts = {}
    for rec in results:
        cat = primary_category(rec.attraction)
        counts[cat] = counts.get(cat, 0) + 1
    assert all(c <= MAX_PER_CATEGORY for c in counts.values()), counts


def test_diversity_skips_third_museum():
    museums = [make_attraction(id=f"m{i}", name=f"Museum {i}", rating=4.9 - i * 0.1)
               for i in range(3)]
    history = make_attraction(id="h", name="History", categories=["HISTORY"], rating=3.0)
    ids = [r.attraction.id for r in recommend(museums + [history], make_request())]
    assert ids == ["m0", "m1", "h"]
