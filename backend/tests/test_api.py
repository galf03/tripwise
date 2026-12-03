"""API tests for /health and /recommendations (needs fastapi + httpx)."""
import pytest

pytest.importorskip("fastapi")
from fastapi.testclient import TestClient  # noqa: E402

from main import app  # noqa: E402

client = TestClient(app)


def test_health():
    response = client.get("/health")
    assert response.status_code == 200
    assert response.json() == {"status": "ok"}


def test_recommendations_returns_scored_results():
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
    assert data["data_source"] == "mock"
    assert 1 <= len(data["results"]) <= 3
    for rec in data["results"]:
        assert 0 <= rec["score"] <= 1
        assert rec["reasons"]
        assert rec["attraction"]["source"] == "mock"


@pytest.mark.parametrize("bad_body", [
    {},                                                         # missing fields
    {"destination": "J", "duration_minutes": 0, "styles": ["CULTURE"]},
    {"destination": "J", "duration_minutes": 120, "styles": []},
    {"destination": "J", "duration_minutes": 120, "styles": ["BEACH_PARTY"]},
])
def test_bad_input_returns_422(bad_body):
    assert client.post("/recommendations", json=bad_body).status_code == 422
