# Tripwise

[![Backend tests](https://github.com/galf03/tripwise/actions/workflows/backend-tests.yml/badge.svg)](https://github.com/galf03/tripwise/actions/workflows/backend-tests.yml)
![Kotlin](https://img.shields.io/badge/Kotlin-Jetpack%20Compose-7F52FF?logo=kotlin&logoColor=white)
![Python](https://img.shields.io/badge/Python-FastAPI-009688?logo=fastapi&logoColor=white)
![Status](https://img.shields.io/badge/status-work%20in%20progress-orange)
[![License: MIT](https://img.shields.io/badge/license-MIT-blue)](LICENSE)

**A personal trip-planning engine: tell it where you are, how much time you have and what you like, and it recommends places that fit you, with a reason for every pick.**

Two people asking for "four hours in Jerusalem" should not get the same answer. Tripwise combines a persistent traveler profile with the request of the day, filters out what can't work, ranks what's left, and explains each recommendation.

> **Status: work in progress.** This is a personal portfolio project (Android + backend + recommender systems). The sections below separate what is built from what is planned.

---

## What works today

| Area | Built |
|---|---|
| **Android app** | Three-step profile questionnaire (15 interest dimensions + difficulty) saved with DataStore; home screen with destination, duration, styles, budget, difficulty and travelers, with validation; navigation that skips onboarding once completed; trip screen with loading / success / error states |
| **Backend (FastAPI)** | `GET /health`, `GET /attractions/search` (Google Places Text Search), `POST /recommendations` (ranked results with scores and reasons) |
| **Ranking engine** | Hard filters → weighted score → human-readable reasons → diversity cap ([`backend/ranking.py`](backend/ranking.py)) |
| **Data** | Google Places adapter that maps place types to Tripwise categories; a clearly labelled mock dataset for offline demos and tests |
| **Tests** | 35 pytest tests covering ranking, the API contract and the Google adapter (with a fake provider, no network) |

**Not yet connected:** the Android app still shows a mock trip; the app ↔ backend connection is the next milestone (see [Roadmap](#roadmap)).

---

## Architecture

```mermaid
flowchart LR
    A["Android app<br/>Kotlin · Jetpack Compose · MVVM"] -->|"TripRequest (JSON)"| B["FastAPI backend"]
    B --> C["Provider adapter<br/>Google Places"]
    C --> D["Normalize<br/>types → categories"]
    D --> E["Ranking engine<br/>filter · score · explain · diversify"]
    E -->|"ranked results + reasons"| A
```

- **Android:** single source of truth per screen (`ViewModel` → `StateFlow<UiState>` → Composable), repositories between UI and data, DataStore for the long-term `TravelProfile`, kept separate from the per-trip `TripRequest`.
- **Backend:** the ranking module is pure Python with no web framework, so it is unit-tested in isolation; provider code sits behind an adapter so another source (e.g. OpenStreetMap) can be added without touching ranking.

---

## How ranking works

1. **Hard filters**: drop places that don't match any requested style (unless *Surprise* is on), cost more than the per-person budget, are harder than the traveler accepts, or take longer than the whole trip.
2. **Score (0–1)**: `0.5 × style match + 0.3 × rating + 0.2 × cost`, each part normalised to 0–1.
3. **Reasons**: every result explains itself, for example *"Matches FOOD_WINE · Within budget (₪60 ≤ ₪100) · Highly rated (4.7★)"*.
4. **Diversity**: at most two results from the same primary category, so a list is never three museums in a row.

**Missing data is never invented.** An unknown price or rating doesn't disqualify a place; it gets a neutral 0.5 for that part of the score and is shown as unknown (*"Price unknown"*). The score is a match score, not a probability that you'll enjoy the place.

### Example

`POST /recommendations`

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

Each result returns the attraction, a `score` and a list of `reasons`, plus a `data_source` field (`"mock"` or `"google"`) so demo data is never shown as live data.

---

## Roadmap

| Stage | Goal |
|---|---|
| **Next** | Recommendations for any destination via Google Places, with clear 502/503 errors when the provider fails |
| **MVP** | Android ↔ backend connection (Retrofit): the app shows real ranked results |
| **Itinerary** | Order the chosen places into a feasible route: visit length, travel time between stops, opening hours; swap a stop and recompute |
| **Group DNA** | Plan for several travelers fairly, so no one ends up with nothing they like; hard limits (budget, accessibility) are never averaged away |
| **Learning** | Feedback after a trip updates the profile; content-based similarity first, learned models only once there is real data |
| **Evaluation** | Hand-labelled test cases with Precision@K, NDCG@K, diversity and constraint-violation rate, compared against the rule-based baseline |

Differentiators planned beyond the core: **Surprise slider** (how much discovery vs. the familiar), **Experience curve** (balancing effort, rest and food across the day) and natural-language requests parsed into the same structured request.

---

## Tech stack

**Android:** Kotlin, Jetpack Compose, Material 3, ViewModel + StateFlow, Navigation Compose, DataStore · min SDK 26
**Backend:** Python, FastAPI, Pydantic, httpx, pytest
**Data:** Google Places API (New), mock JSON dataset

---

## Run it locally

### Backend with Docker (API + PostgreSQL)

```bash
cp backend/.env.example backend/.env   # then put your Google Places key in it
docker compose up --build
```

Open http://127.0.0.1:8000/docs to try every endpoint. PostgreSQL starts next to the API with the schema from [`db/init.sql`](db/init.sql) (design: [`docs/database.md`](docs/database.md)), reachable from your machine on port 5433. The API does not use the database yet.

Without a key the server still starts, but Google calls (`/attractions/search`, `POST /recommendations`) return 503.

```bash
docker compose exec api python -m pytest   # 43 tests, no network needed
docker compose down                        # stop; add -v to also delete the database
```

### Backend without Docker

```bash
cd backend
python -m pip install -r requirements.txt
cp .env.example .env          # then put your Google Places key in .env
uvicorn main:app --reload
python -m pytest
```

### Android

Open the project root in Android Studio, let Gradle sync, and run the `app` configuration on an emulator or a device (Android 8.0+).

---

## Project structure

```
app/                     Android app (Kotlin, Compose)
  model/                 TripRequest, TravelProfile, Attraction, TripPlan …
  ui/profileSetup/       onboarding questionnaire
  ui/home/               trip request form
  ui/TripPlanning/       results / trip screen
  data/                  DataStore, repositories, mock data
backend/                 FastAPI service
  main.py                endpoints
  models.py              Pydantic API models
  ranking.py             recommendation engine
  google_places.py       Google Places adapter
  data/                  mock dataset
  tests/                 pytest suite
  Dockerfile             image of the API
db/init.sql              PostgreSQL schema, loaded on first start
docs/database.md         schema design and what is stored from Google
docker-compose.yml       API + PostgreSQL for local development
```

---

*Formerly TravelDNA. The Android package is still `com.gal.traveldna`; renaming it would reinstall the app and drop saved profiles, so it is left for a later release.*

---

## License

[MIT](LICENSE)
