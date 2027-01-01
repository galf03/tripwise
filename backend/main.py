from typing import List

from fastapi import FastAPI, HTTPException
from models import Attraction, RecommendationResponse, TripRequest, TripStyle
from ranking import recommend
from google_places import ProviderBadResponse, ProviderUnavailable, search_places

app = FastAPI(
    title="Tripwise Backend",
    version="0.2.0"
)

# What we type into Google for each style; {} is replaced by the destination.
# One general "tourist attractions" search misses whole styles (e.g. no
# beaches for WATER in Tel Aviv), so each chosen style gets its own search.
STYLE_QUERIES = {
    TripStyle.WATER: "beaches and lakes in {}",
    TripStyle.ADVENTURE: "hiking trails and adventure parks in {}",
    TripStyle.RELAX: "parks, gardens and viewpoints in {}",
    TripStyle.FOOD_WINE: "restaurants, markets and wineries in {}",
    TripStyle.CULTURE: "museums and historical sites in {}",
    TripStyle.SURPRISE: "tourist attractions in {}",
}


def build_queries(destination: str, styles: List[TripStyle]) -> List[str]:
    """One Google search text per chosen style, without repeats."""
    queries = []
    for style in styles:
        query = STYLE_QUERIES[style].format(destination)
        if query not in queries:
            queries.append(query)
    return queries


def fetch_attractions(queries: List[str]) -> List[Attraction]:
    """Run every search and merge the results; a place found twice is kept once."""
    attractions = []
    seen_ids = set()
    for query in queries:
        for attraction in search_places(query):
            if attraction.id not in seen_ids:
                seen_ids.add(attraction.id)
                attractions.append(attraction)
    return attractions


@app.get("/health")
def health_check():
    return {"status": "ok"}


@app.get("/attractions/search")
def search_attractions(query: str):
    try:
        return search_places(query)
    except ProviderUnavailable as e:
        # We could not reach Google (no key, timeout, no network).
        raise HTTPException(status_code=503, detail=str(e))
    except ProviderBadResponse as e:
        # Google answered with an error status (bad key, quota...).
        raise HTTPException(status_code=502, detail=str(e))


@app.post("/recommendations", response_model=RecommendationResponse)
def get_recommendations(request: TripRequest):
    queries = build_queries(request.destination, request.styles)
    try:
        attractions = fetch_attractions(queries)
    except ProviderUnavailable as e:
        raise HTTPException(status_code=503, detail=str(e))
    except ProviderBadResponse as e:
        raise HTTPException(status_code=502, detail=str(e))
    results = recommend(attractions, request)
    return RecommendationResponse(
        destination=request.destination,
        data_source="google",
        results=results,
    )
