import os
from pathlib import Path

import httpx
from dotenv import load_dotenv
from models import Attraction


load_dotenv(Path(__file__).with_name(".env"))

api_key = os.getenv("GOOGLE_PLACES_API_KEY")
if not api_key:
    raise RuntimeError("Missing GOOGLE_PLACES_API_KEY in .env")
def map_google_place(place: dict) -> Attraction:
    return Attraction(
        id=place["id"],
        name=place["displayName"]["text"],
        address=place.get("formattedAddress"),
    )
def search_places(text_query: str):
    url = "https://places.googleapis.com/v1/places:searchText"

    headers = {
        "Content-Type": "application/json",
        "X-Goog-Api-Key": api_key,
        "X-Goog-FieldMask": (
            "places.id,"
            "places.displayName,"
            "places.formattedAddress,"
            "places.location,"
            "places.types"
        ),
    }

    body = {
        "textQuery": text_query,
        "pageSize": 500,
    }
    response = httpx.post(
        url,
        headers=headers,
        json=body,
        timeout=15.0,
    )

    print("Status code:", response.status_code)

    response.raise_for_status()

    data = response.json()
    google_places = data.get("places", [])

    attractions = []

    for place in google_places:
        attraction = map_google_place(place)
        attractions.append(attraction)

    return attractions

if __name__ == "__main__":
    if __name__ == "__main__":
        data = search_places("parks in Jerusalem")

        places = data.get("places", [])

        print(f"Found {len(places)} places")

        for place in places:
            place_id = place.get("id", "")
            name = place.get("displayName", {}).get("text", "")
            address = place.get("formattedAddress", "")

            print(f"ID: {place_id}")
            print(f"Name: {name}")
            print(f"Address: {address}")
            print()