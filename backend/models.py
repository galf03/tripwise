from enum import Enum
from typing import List, Optional

from pydantic import BaseModel, Field


class TripStyle(str, Enum):
    """Same values as the Android enum TripStyle."""
    WATER = "WATER"
    ADVENTURE = "ADVENTURE"
    RELAX = "RELAX"
    FOOD_WINE = "FOOD_WINE"
    CULTURE = "CULTURE"
    SURPRISE = "SURPRISE"


class Difficulty(str, Enum):
    """Same values as the Android enum Difficulty."""
    EASY = "EASY"
    MEDIUM = "MEDIUM"
    HARD = "HARD"

    @property
    def level(self) -> int:
        """1 = easy, 2 = medium, 3 = hard. Lets us compare with <=."""
        return {"EASY": 1, "MEDIUM": 2, "HARD": 3}[self.value]


class Coordinates(BaseModel):
    latitude: float
    longitude: float


class Attraction(BaseModel):
    id: str
    name: str
    address: Optional[str] = None
    # Everything below is nullable: a real provider (Google / OSM) will not
    # always give us these fields, and the ranking must survive that.
    categories: List[str] = Field(default_factory=list)
    types: List[str] = Field(default_factory=list)  # raw Google place types
    rating: Optional[float] = None              # 1.0 - 5.0
    visit_duration_min: Optional[int] = None    # typical visit length
    price_ils: Optional[float] = None           # per person, 0 = free
    difficulty: Optional[Difficulty] = None
    location: Optional[Coordinates] = None
    source: str = "google"                      # "mock" for demo data


class TripRequest(BaseModel):
    destination: str = Field(min_length=1)
    duration_minutes: int = Field(gt=0, le=24 * 60)
    styles: List[TripStyle] = Field(min_length=1)
    budget_per_person_ils: Optional[float] = Field(default=None, ge=0)
    difficulty: Difficulty = Difficulty.MEDIUM
    top_k: int = Field(default=5, ge=1, le=20)


class Recommendation(BaseModel):
    attraction: Attraction
    score: float = Field(ge=0, le=1)
    reasons: List[str]


class RecommendationResponse(BaseModel):
    destination: str
    data_source: str
    results: List[Recommendation]
