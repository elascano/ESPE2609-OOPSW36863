# @author Lesly Muzo
from .farm_animal import FarmAnimal

class Cow(FarmAnimal):
    def __init__(self, producing_milk, liters_per_week, animal_id, breed, born_on_date):
        super().__init__(animal_id, breed, born_on_date)
        self.producing_milk = producing_milk
        self.liters_per_week = liters_per_week

    def milk(self):
        print("The cow is being milked.")

    def __str__(self):
        return f"Cow({super().__str__()}, producing_milk={self.producing_milk}, liters/week={self.liters_per_week})"
