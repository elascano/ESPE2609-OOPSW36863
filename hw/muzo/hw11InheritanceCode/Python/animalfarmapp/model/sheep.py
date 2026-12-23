# @author Lesly Muzo
from .farm_animal import FarmAnimal

class Sheep(FarmAnimal):
    def __init__(self, last_shearing, animal_id, breed, born_on_date):
        super().__init__(animal_id, breed, born_on_date)
        self.last_shearing = last_shearing

    def __str__(self):
        return f"Sheep({super().__str__()}, last_shearing={self.last_shearing})"
