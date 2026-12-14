from dataclasses import dataclass, field
from typing import List


@dataclass
class Contact:
    id: int
    first_name: str
    last_name: str
    age: int
    contact_type: str
    sex: str
    hobbies: List[str] = field(default_factory=list)
    comments: str = ""