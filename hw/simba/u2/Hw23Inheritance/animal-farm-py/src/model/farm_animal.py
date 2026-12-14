from datetime import date


class FarmAnimal:
    def __init__(self, animal_id: int, breed: str, born_on_date: date) -> None:
        self._id = animal_id
        self._breed = breed
        self._born_on_date = born_on_date

    @property
    def id(self) -> int:
        return self._id

    @id.setter
    def id(self, value: int) -> None:
        self._id = value

    @property
    def breed(self) -> str:
        return self._breed

    @breed.setter
    def breed(self, value: str) -> None:
        self._breed = value

    @property
    def born_on_date(self) -> date:
        return self._born_on_date

    @born_on_date.setter
    def born_on_date(self, value: date) -> None:
        self._born_on_date = value

    def get_age_in_months(self) -> int:
        today = date.today()
        years_diff = today.year - self._born_on_date.year
        months_diff = today.month - self._born_on_date.month
        return max(0, years_diff * 12 + months_diff)

    def get_summary(self) -> str:
        return f"ID: {self._id} | Breed: {self._breed} | Born: {self._born_on_date.isoformat()}"