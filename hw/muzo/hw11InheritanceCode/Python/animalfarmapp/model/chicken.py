# @author Lesly Muzo
from .farm_animal import FarmAnimal

class Chicken(FarmAnimal):
    def __init__(self, molting, eggs_per_month, is_meat, animal_id, breed, born_on_date):
        super().__init__(animal_id, breed, born_on_date)
        self.molting = molting
        self.eggs_per_month = eggs_per_month
        self.is_meat = is_meat

    def __str__(self):
        return f"Chicken({super().__str__()}, molting={self.molting}, eggs={self.eggs_per_month}, meat={self.is_meat})"
