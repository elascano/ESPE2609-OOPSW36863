from datetime import date
from src.model.farm_animal import FarmAnimal


class Cow(FarmAnimal):
    def __init__(
        self,
        animal_id: int,
        breed: str,
        born_on_date: date,
        is_producing_milk: bool,
        liters_per_week: float,
    ) -> None:
        super().__init__(animal_id, breed, born_on_date)
        self._is_producing_milk = is_producing_milk
        self._liters_per_week = liters_per_week

    @property
    def is_producing_milk(self) -> bool:
        return self._is_producing_milk

    @is_producing_milk.setter
    def is_producing_milk(self, value: bool) -> None:
        self._is_producing_milk = value

    @property
    def liters_per_week(self) -> float:
        return self._liters_per_week

    @liters_per_week.setter
    def liters_per_week(self, value: float) -> None:
        self._liters_per_week = value

    def milk(self) -> str:
        if not self._is_producing_milk:
            return f"Cow #{self.id} is not producing milk right now."
        return f"Milking cow #{self.id} ({self._liters_per_week} L/week)."

    def get_summary(self) -> str:
        return (
            f"[Cow]     {super().get_summary()} | Producing milk: {self._is_producing_milk} | "
            f"Liters/week: {self._liters_per_week}"
        )