# TravelDNA Backend

FastAPI backend for the TravelDNA / Tripwise project.

## Install dependencies

```bash
python -m pip install -r requirements.txt
```

## Run the backend

```bash
uvicorn main:app --reload
```

Open http://127.0.0.1:8000/docs to try the API.

## Run the tests

```bash
python -m pytest
```

## Endpoints

| Method | Path | What it does |
|---|---|---|
| GET | `/health` | Liveness check |
| GET | `/attractions/search?query=...` | Google Places text search (needs `GOOGLE_PLACES_API_KEY` in `.env`) |
| POST | `/recommendations` | Ranked attractions for a `TripRequest` (Jerusalem demo data) |

### Example request

```json
{
  "destination": "Jerusalem",
  "duration_minutes": 240,
  "styles": ["FOOD_WINE", "CULTURE"],
  "budget_per_person_ils": 100,
  "difficulty": "MEDIUM",
  "top_k": 5
}
```

## How ranking works (`ranking.py`)

1. **Hard filters**: style match (SURPRISE = any), price ≤ budget, difficulty ≤ requested, visit ≤ trip length. Missing data is allowed through.
2. **Score 0–1**: `0.5·style + 0.3·rating + 0.2·cost`. Each part is normalised to 0–1; missing values get 0.5.
3. **Reasons**: a short explanation for every result ("Matches FOOD_WINE", "Within budget (₪60 ≤ ₪100)").
4. **Diversity**: at most 2 results with the same primary category.

Data is **mock** (`data/jerusalem_mock.json`, approximate values, `source: "mock"`).
