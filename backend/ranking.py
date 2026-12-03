"""Day 10 - first version of the recommendation ranking.

Pipeline:  candidates -> hard filters -> weighted score -> diversity -> top-K

    1. Hard filters   (10.1) remove anything the user can't or won't do.
    2. Score 0..1     (10.2) style match + rating + cost, weighted.
    3. Reasons        (10.3) short human-readable explanation per result.
    4. Diversity      (10.5) at most MAX_PER_CATEGORY from the same category.

This module is pure Python (no FastAPI) so it is easy to unit-test.
"""
from collections import Counter
from typing import Dict, List, Optional, Set, Tuple

from models import Attraction, Recommendation, TripRequest, TripStyle

# --- Configuration -----------------------------------------------------------

# Which attraction categories satisfy each trip style.
STYLE_CATEGORIES: Dict[TripStyle, Set[str]] = {
    TripStyle.WATER: {"WATER"},
    TripStyle.ADVENTURE: {"ADVENTURE", "HIKE"},
    TripStyle.RELAX: {"RELAX", "PARK", "NATURE", "VIEWPOINT"},
    TripStyle.FOOD_WINE: {"FOOD", "WINE", "MARKET"},
    TripStyle.CULTURE: {"MUSEUM", "HISTORY", "RELIGIOUS", "ART"},
    # SURPRISE is a wildcard - handled separately below.
}

# Weights must sum to 1.0 so the final score stays in [0, 1].
WEIGHTS = {"style": 0.5, "rating": 0.3, "cost": 0.2}

DEFAULT_VISIT_MIN = 60       # used when an attraction has no duration
NEUTRAL = 0.5                # score for "we don't know" (missing data)
MAX_PER_CATEGORY = 2         # diversity rule (10.5)


# --- 10.1 Hard filters -------------------------------------------------------

def matched_styles(attraction: Attraction, styles: List[TripStyle]) -> List[TripStyle]:
    """The requested styles (except SURPRISE) that this attraction satisfies."""
    cats = set(attraction.categories)
    return [s for s in styles
            if s != TripStyle.SURPRISE and cats & STYLE_CATEGORIES[s]]


def passes_hard_filters(attraction: Attraction, req: TripRequest) -> bool:
    # Style: must match at least one style, unless the user chose SURPRISE.
    if TripStyle.SURPRISE not in req.styles and not matched_styles(attraction, req.styles):
        return False

    # Budget: an unknown price is allowed (we can't prove it's too expensive).
    if (req.budget_per_person_ils is not None
            and attraction.price_ils is not None
            and attraction.price_ils > req.budget_per_person_ils):
        return False

    # Difficulty: the place may not be harder than what the user accepts.
    if (attraction.difficulty is not None
            and attraction.difficulty.level > req.difficulty.level):
        return False

    # Duration: a single visit must fit inside the whole trip.
    visit = attraction.visit_duration_min or DEFAULT_VISIT_MIN
    if visit > req.duration_minutes:
        return False

    return True


# --- 10.2 Score components (each one is already in [0, 1]) -------------------

def style_score(attraction: Attraction, req: TripRequest) -> float:
    """Share of the requested styles that this place covers."""
    real_styles = [s for s in req.styles if s != TripStyle.SURPRISE]
    if not real_styles:          # only SURPRISE was chosen -> no preference
        return NEUTRAL
    return len(matched_styles(attraction, real_styles)) / len(real_styles)


def rating_score(attraction: Attraction) -> float:
    """Min-max normalisation of a 1..5 rating to 0..1."""
    if attraction.rating is None:
        return NEUTRAL
    return min(max((attraction.rating - 1.0) / 4.0, 0.0), 1.0)


def cost_score(attraction: Attraction, req: TripRequest, max_price: float) -> float:
    """Cheaper = better. Free = 1.0.

    With a budget:     1 - price / budget   (after filtering, price <= budget)
    Without a budget:  1 - price / most expensive candidate
    """
    if attraction.price_ils is None:
        return NEUTRAL
    reference = req.budget_per_person_ils or max_price
    if reference <= 0:           # budget 0, or every candidate is free
        return 1.0
    return min(max(1.0 - attraction.price_ils / reference, 0.0), 1.0)


def score_attraction(attraction: Attraction, req: TripRequest,
                     max_price: float) -> Tuple[float, Dict[str, float]]:
    parts = {
        "style": style_score(attraction, req),
        "rating": rating_score(attraction),
        "cost": cost_score(attraction, req, max_price),
    }
    total = sum(WEIGHTS[name] * value for name, value in parts.items())
    return round(total, 3), parts


# --- 10.3 Reasons ------------------------------------------------------------

def build_reasons(attraction: Attraction, req: TripRequest) -> List[str]:
    reasons = [f"Matches {s.value}" for s in matched_styles(attraction, req.styles)]
    if TripStyle.SURPRISE in req.styles and not reasons:
        reasons.append("Surprise pick")

    if attraction.price_ils is None:
        reasons.append("Price unknown")
    elif attraction.price_ils == 0:
        reasons.append("Free entry")
    elif req.budget_per_person_ils is not None:
        reasons.append(f"Within budget (₪{attraction.price_ils:g} ≤ ₪{req.budget_per_person_ils:g})")

    if attraction.rating is not None and attraction.rating >= 4.5:
        reasons.append(f"Highly rated ({attraction.rating:g}★)")

    if attraction.visit_duration_min:
        reasons.append(f"~{attraction.visit_duration_min} min visit")
    return reasons


# --- 10.5 Diversity ----------------------------------------------------------

def primary_category(attraction: Attraction) -> str:
    return attraction.categories[0] if attraction.categories else "OTHER"


def diversify(ranked: List[Recommendation], k: int,
              max_per_category: int = MAX_PER_CATEGORY) -> List[Recommendation]:
    """Greedy: walk the list best-first and skip a place whose primary
    category is already used `max_per_category` times. May return fewer
    than k results - we prefer that over breaking the rule."""
    picked: List[Recommendation] = []
    counts: Counter = Counter()
    for rec in ranked:
        cat = primary_category(rec.attraction)
        if counts[cat] >= max_per_category:
            continue
        picked.append(rec)
        counts[cat] += 1
        if len(picked) == k:
            break
    return picked


# --- Public entry point ------------------------------------------------------

def recommend(attractions: List[Attraction], req: TripRequest,
              k: Optional[int] = None) -> List[Recommendation]:
    k = k or req.top_k
    candidates = [a for a in attractions if passes_hard_filters(a, req)]
    if not candidates:
        return []

    max_price = max((a.price_ils for a in candidates if a.price_ils is not None),
                    default=0.0)

    ranked: List[Recommendation] = []
    for a in candidates:
        score, _parts = score_attraction(a, req, max_price)
        ranked.append(Recommendation(attraction=a, score=score,
                                     reasons=build_reasons(a, req)))

    # Highest score first; ties broken by name so results are deterministic.
    ranked.sort(key=lambda r: (-r.score, r.attraction.name))
    return diversify(ranked, k)
