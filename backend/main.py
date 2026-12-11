from fastapi import FastAPI

from mock_data import load_mock_attractions
from models import RecommendationResponse, TripRequest
from ranking import recommend

app = FastAPI(
    title="TravelDNA Backend",
    version="0.2.0"
)


@app.get("/health")
def health_check():
    return {"status": "ok"}


@app.get("/attractions/search")
def search_attractions(query: str):
    # Imported here so the app (and the tests) start without a Google key.
    from google_places import search_places
    return search_places(query)


@app.post("/recommendations", response_model=RecommendationResponse)
def get_recommendations(request: TripRequest):
    # MVP: Jerusalem demo data only, whatever destination was typed.
    results = recommend(load_mock_attractions(), request)
    return RecommendationResponse(
        destination=request.destination,
        data_source="mock",
        results=results,
    )
