from datetime import date
from src.model.farm_animal import FarmAnimal


class Sheep(FarmAnimal):
    def __init__(
        self,
        animal_id: int,
        breed: str,
        born_on_date: date,
        last_shearing: date,
        wool_weight_kg: float,
        is_ready_to_shear: bool,
    ) -> None:
        super().__init__(animal_id, breed, born_on_date)
        self._last_shearing = last_shearing
        self._wool_weight_kg = wool_weight_kg
        self._is_ready_to_shear = is_ready_to_shear

    @property
    def last_shearing(self) -> date:
        return self._last_shearing

    @last_shearing.setter
    def last_shearing(self, value: date) -> None:
        self._last_shearing = value

    @property
    def wool_weight_kg(self) -> float:
        return self._wool_weight_kg

    @wool_weight_kg.setter
    def wool_weight_kg(self, value: float) -> None:
        self._wool_weight_kg = value

    @property
    def is_ready_to_shear(self) -> bool:
        return self._is_ready_to_shear

    @is_ready_to_shear.setter
    def is_ready_to_shear(self, value: bool) -> None:
        self._is_ready_to_shear = value

    def shear(self) -> str:
        if not self._is_ready_to_shear:
            return f"Sheep #{self.id} is not ready to shear yet."
        self._is_ready_to_shear = False
        self._last_shearing = date.today()
        return f"Sheep #{self.id} sheared successfully ({self._wool_weight_kg} kg of wool collected)."

    def get_summary(self) -> str:
        return (
            f"[Sheep]   {super().get_summary()} | Last shearing: {self._last_shearing.isoformat()} | "
            f"Wool: {self._wool_weight_kg} kg | Ready: {self._is_ready_to_shear}"
        )