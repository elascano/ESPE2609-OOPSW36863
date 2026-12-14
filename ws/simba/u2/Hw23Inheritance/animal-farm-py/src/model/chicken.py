from datetime import date
from src.model.farm_animal import FarmAnimal


class Chicken(FarmAnimal):
    def __init__(
        self,
        animal_id: int,
        breed: str,
        born_on_date: date,
        is_molting: bool,
        eggs_per_month: int,
        is_meat: bool,
    ) -> None:
        super().__init__(animal_id, breed, born_on_date)
        self._is_molting = is_molting
        self._eggs_per_month = eggs_per_month
        self._is_meat = is_meat

    @property
    def is_molting(self) -> bool:
        return self._is_molting

    @is_molting.setter
    def is_molting(self, value: bool) -> None:
        self._is_molting = value

    @property
    def eggs_per_month(self) -> int:
        return self._eggs_per_month

    @eggs_per_month.setter
    def eggs_per_month(self, value: int) -> None:
        self._eggs_per_month = value

    @property
    def is_meat(self) -> bool:
        return self._is_meat

    @is_meat.setter
    def is_meat(self, value: bool) -> None:
        self._is_meat = value

    def get_summary(self) -> str:
        return (
            f"[Chicken] {super().get_summary()} | Molting: {self._is_molting} | "
            f"Eggs/month: {self._eggs_per_month} | Meat: {self._is_meat}"
        )