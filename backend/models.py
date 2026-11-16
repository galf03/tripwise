from typing import Optional

from pydantic import BaseModel


class Attraction(BaseModel):
    id: str
    name: str
    address: Optional[str] = None