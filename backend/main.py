from fastapi import FastAPI
from google_places import search_places

app = FastAPI(
    title="TravelDNA Backend",
    version="0.1.0"
)

@app.get("/health")
def health_check():
    return {"status": "ok"}

@app.get("/attractions/search")
def search_attractions(query: str):
    return search_places(query)