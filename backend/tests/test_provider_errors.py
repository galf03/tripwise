"""API tests: a Google Places failure returns 502/503, never 500.

Google is never called here: httpx.post is replaced by a fake.
"""
import httpx
import pytest

pytest.importorskip("fastapi")
from fastapi.testclient import TestClient  # noqa: E402

import google_places  # noqa: E402
from main import app  # noqa: E402

client = TestClient(app)
SEARCH_URL = "https://places.googleapis.com/v1/places:searchText"


def fake_google_status(status_code):
    """A fake httpx.post that answers with the given HTTP status."""
    def fake_post(*args, **kwargs):
        return httpx.Response(status_code, request=httpx.Request("POST", SEARCH_URL))
    return fake_post


def fake_google_timeout(*args, **kwargs):
    raise httpx.ConnectTimeout("timed out")


def test_missing_key_returns_503(monkeypatch):
    monkeypatch.delenv("GOOGLE_PLACES_API_KEY", raising=False)
    response = client.get("/attractions/search", params={"query": "parks"})
    assert response.status_code == 503
    assert "GOOGLE_PLACES_API_KEY" in response.json()["detail"]


def test_timeout_returns_503(monkeypatch):
    monkeypatch.setenv("GOOGLE_PLACES_API_KEY", "fake-key")
    monkeypatch.setattr(google_places.httpx, "post", fake_google_timeout)
    response = client.get("/attractions/search", params={"query": "parks"})
    assert response.status_code == 503


@pytest.mark.parametrize("status_code", [403, 429, 500])
def test_google_error_status_returns_502(monkeypatch, status_code):
    monkeypatch.setenv("GOOGLE_PLACES_API_KEY", "fake-key")
    monkeypatch.setattr(google_places.httpx, "post", fake_google_status(status_code))
    response = client.get("/attractions/search", params={"query": "parks"})
    assert response.status_code == 502
    assert str(status_code) in response.json()["detail"]


def test_google_success_returns_places(monkeypatch):
    monkeypatch.setenv("GOOGLE_PLACES_API_KEY", "fake-key")

    def fake_post(*args, **kwargs):
        body = {"places": [{"id": "fake-1", "displayName": {"text": "Fake Museum"},
                            "types": ["museum"]}]}
        return httpx.Response(200, json=body, request=httpx.Request("POST", SEARCH_URL))

    monkeypatch.setattr(google_places.httpx, "post", fake_post)
    response = client.get("/attractions/search", params={"query": "museums"})
    assert response.status_code == 200
    data = response.json()
    assert data[0]["name"] == "Fake Museum"
    assert data[0]["categories"] == ["MUSEUM"]
    assert data[0]["rating"] is None  # unknown stays unknown
