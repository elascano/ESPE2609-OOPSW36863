# @author Lesly Muzo
from .farm_animal import FarmAnimal

class Pig(FarmAnimal):
    def __init__(self, is_meat, animal_id, breed, born_on_date):
        super().__init__(animal_id, breed, born_on_date)
        self.is_meat = is_meat

    def __str__(self):
        return f"Pig({super().__str__()}, meat={self.is_meat})"
