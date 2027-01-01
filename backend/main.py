from fastapi import FastAPI, HTTPException
from mock_data import load_mock_attractions
from models import RecommendationResponse, TripRequest
from ranking import recommend
from tripwise.backend.google_places import ProviderUnavailable, ProviderBadResponse

app = FastAPI(
    title="Tripwise Backend",
    version="0.2.0"
)


@app.get("/health")
def health_check():
    return {"status": "ok"}


@app.get("/attractions/search")
def search_attractions(query: str):
    # Imported here so the app (and the tests) start without a Google key.
    from google_places import search_places
    try:
        return search_places(query)
    except ProviderUnavailable as e:
        # כתוב כאן: raise HTTPException עם status_code=503, ו-detail עם ההודעה
        except ProviderBadResponse as e:
        # כתוב כאן: raise HTTPException עם status_code=502, ו-detail עם ההודעה


@app.post("/recommendations", response_model=RecommendationResponse)
def get_recommendations(request: TripRequest):
    # MVP: Jerusalem demo data only, whatever destination was typed.
    results = recommend(load_mock_attractions(), request)
    return RecommendationResponse(
        destination=request.destination,
        data_source="mock",
        results=results,
    )
