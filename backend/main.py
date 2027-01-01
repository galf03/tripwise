from fastapi import FastAPI, HTTPException
from mock_data import load_mock_attractions
from models import RecommendationResponse, TripRequest
from ranking import recommend
from google_places import ProviderBadResponse, ProviderUnavailable, search_places

app = FastAPI(
    title="Tripwise Backend",
    version="0.2.0"
)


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
    # MVP: Jerusalem demo data only, whatever destination was typed.
    results = recommend(load_mock_attractions(), request)
    return RecommendationResponse(
        destination=request.destination,
        data_source="mock",
        results=results,
    )
