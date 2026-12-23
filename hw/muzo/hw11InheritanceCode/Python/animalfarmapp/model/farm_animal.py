# @author Lesly Muzo
from datetime import date

class FarmAnimal:
    def __init__(self, animal_id: int, breed: str, born_on_date: date):
        self.id = animal_id
        self.breed = breed
        self.born_on_date = born_on_date

    def get_age_in_months(self):
        today = date.today()
        months = (today.year - self.born_on_date.year) * 12 + today.month - self.born_on_date.month
        if today.day < self.born_on_date.day:
            months -= 1
        return max(months, 0)

    def __str__(self):
        return f"id={self.id}, breed={self.breed}, born={self.born_on_date}"
