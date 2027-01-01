"""Google Places provider: searches places and converts them to Attraction.

Flow:  text query -> Google Text Search -> map_google_place -> List[Attraction]

Google does not supply a price in ILS, a visit duration or a difficulty, so
those fields stay None (unknown).
Run "python google_places.py" from backend/ for a manual check (real request).
"""
import os
from pathlib import Path
from typing import List

import httpx
from dotenv import load_dotenv
from models import Attraction



load_dotenv(Path(__file__).with_name(".env"))

class ProviderError(Exception):
    """Google Places could not give us an answer."""




class ProviderUnavailable(ProviderError):
    """We could not reach Google (timeout, no network, no API key)."""

class ProviderBadResponse(ProviderError):
    """Google answered with an error status (bad key, quota...)."""

# Google place type -> our category (the categories in ranking.STYLE_CATEGORIES).
# Types that are not listed here are ignored.
# Full list: https://developers.google.com/maps/documentation/places/web-service/place-types

GOOGLE_TYPE_TO_CATEGORY = {
    # WATER
    "beach": "WATER",
    "lake": "WATER",
    "river": "WATER",
    "marina": "WATER",
    "water_park": "WATER",

    # ADVENTURE
    # Known noise: Google also tags some city squares as "hiking_area".
    "hiking_area": "HIKE",
    "adventure_sports_center": "ADVENTURE",
    "amusement_park": "ADVENTURE",
    "off_roading_area": "ADVENTURE",

    # RELAX
    "spa": "RELAX",
    "park": "PARK",
    "city_park": "PARK",
    "garden": "PARK",
    "botanical_garden": "PARK",
    "national_park": "NATURE",
    "nature_preserve": "NATURE",
    "woods": "NATURE",
    "mountain_peak": "VIEWPOINT",
    "observation_deck": "VIEWPOINT",
    "scenic_spot": "VIEWPOINT",

    # FOOD_WINE
    "restaurant": "FOOD",
    "cafe": "FOOD",
    "bakery": "FOOD",
    "winery": "WINE",
    "vineyard": "WINE",
    "wine_bar": "WINE",
    "market": "MARKET",
    "farmers_market": "MARKET",
    "flea_market": "MARKET",

    # CULTURE
    "museum": "MUSEUM",
    "history_museum": "MUSEUM",
    "art_museum": "ART",
    "art_gallery": "ART",
    "historical_landmark": "HISTORY",
    "historical_place": "HISTORY",
    "monument": "HISTORY",
    "castle": "HISTORY",
    "church": "RELIGIOUS",
    "mosque": "RELIGIOUS",
    "synagogue": "RELIGIOUS",
}

def convert_categories(types: List[str])->List[str]:
    """Translate Google place types to our categories.

    Types missing from GOOGLE_TYPE_TO_CATEGORY are skipped and duplicates are
    removed. Google's order is kept, because ranking.primary_category uses the
    first category.

    Example: ["park", "garden", "establishment"] -> ["PARK"]
    """
    cat=[]
    for i in types:
        if(i in GOOGLE_TYPE_TO_CATEGORY and GOOGLE_TYPE_TO_CATEGORY[i] not in cat ):

            cat.append(GOOGLE_TYPE_TO_CATEGORY[i])
    return cat


def map_google_place(place: dict) -> Attraction:
    """Convert one raw place from Google's response to an Attraction.

    Only id and displayName are required. Other missing fields stay unknown
    (None), or an empty list for types and categories.
    """
    return Attraction(
        id=place["id"],
        name=place["displayName"]["text"],
        address=place.get("formattedAddress"),
        rating=place.get("rating"),
        location=place.get("location"),
        types=place.get("types",[]),
        categories=convert_categories(place.get("types", []))
    )


def search_places(text_query: str):
    """Search Google Places by free text and return a list of Attraction.

    Returns up to 20 results (Google's maximum per request). Only the fields
    in X-Goog-FieldMask are returned by Google.

    Raises ProviderUnavailable if there is no API key or Google can't be reached,
    and ProviderBadResponse if Google answers with an error status.
    """

    api_key = os.getenv("GOOGLE_PLACES_API_KEY")
    if not api_key:
        raise ProviderUnavailable("Missing GOOGLE_PLACES_API_KEY in .env")
    url = "https://places.googleapis.com/v1/places:searchText"

    headers = {
        "Content-Type": "application/json",
        "X-Goog-Api-Key": api_key,
        "X-Goog-FieldMask": (
            "places.id,"
            "places.displayName,"
            "places.formattedAddress,"
            "places.location,"
            "places.types,"
            "places.rating"
        ),
    }

    body = {
        "textQuery": text_query,
        "pageSize": 20,
    }
    try:
        response = httpx.post(
        url,
        headers=headers,
        json=body,
        timeout=15.0,
        )

        print("Status code:", response.status_code)

        response.raise_for_status()
    except httpx.HTTPStatusError as e:
        raise ProviderBadResponse(f"Google returned {e.response.status_code}") from e

    except httpx.RequestError as e:
        raise ProviderUnavailable(f"Could not reach Google: {e}") from e

    data = response.json()
    google_places = data.get("places", [])


    attractions = []

    for place in google_places:
        attraction = map_google_place(place)
        attractions.append(attraction)

    return attractions


if __name__ == "__main__":
    places = search_places("tourist attractions in Tel Aviv")



    print(f"Found {len(places)} places")

    for place in places:
        place_id = place.id
        name = place.name
        address = place.address
        types=place.types



        print(f"ID: {place_id}")
        print(f"Name: {name}")
        print(f"Address: {address}")
        print(f"Rating: {place.rating}")
        print(f"location: {place.location}")
        print(f"types: {place.types}")
        print()