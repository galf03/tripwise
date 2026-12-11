"""Demo data for Jerusalem.

All values (ratings, prices, durations) are approximate and hand-written for
development. Every attraction is marked source="mock" so the app can show a
"demo data" label. Replace with a real provider (OSM / Google) later.
"""
import json
from functools import lru_cache
from pathlib import Path
from typing import List

from models import Attraction

DATA_FILE = Path(__file__).parent / "data" / "jerusalem_mock.json"


@lru_cache(maxsize=1)
def load_mock_attractions() -> List[Attraction]:
    raw = json.loads(DATA_FILE.read_text(encoding="utf-8"))
    return [Attraction(**item, source="mock") for item in raw]
