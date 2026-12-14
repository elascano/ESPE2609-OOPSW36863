from typing import Optional
from src.model.farm_animal import FarmAnimal
from src.model.cow import Cow
from src.model.sheep import Sheep


class FarmController:
    def __init__(self) -> None:
        self._animals: list[FarmAnimal] = []

    def add_animal(self, animal: FarmAnimal) -> None:
        self._animals.append(animal)

    def get_all_animals(self) -> list[FarmAnimal]:
        return self._animals

    def find_by_id(self, animal_id: int) -> Optional[FarmAnimal]:
        for animal in self._animals:
            if animal.id == animal_id:
                return animal
        return None

    def milk_cow_by_id(self, animal_id: int) -> str:
        animal = self.find_by_id(animal_id)
        if animal is None:
            return f"No animal found with ID {animal_id}."
        if not isinstance(animal, Cow):
            return f"Animal with ID {animal_id} is not a cow."
        return animal.milk()

    def shear_sheep_by_id(self, animal_id: int) -> str:
        animal = self.find_by_id(animal_id)
        if animal is None:
            return f"No animal found with ID {animal_id}."
        if not isinstance(animal, Sheep):
            return f"Animal with ID {animal_id} is not a sheep."
        return animal.shear()