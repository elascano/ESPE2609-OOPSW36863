# @author Lesly Muzo
from datetime import date
from animalfarmapp.model import Chicken, Cow, FarmAnimal, Pig, Sheep

def main():
    animals = [
        FarmAnimal(1, "Holstein", date(2022, 3, 10)),
        Chicken(False, 20, True, 2, "Plymouth Rock", date(2023, 5, 2)),
        Cow(True, 120.5, 3, "Jersey", date(2020, 8, 14)),
        Pig(True, 4, "Duroc", date(2021, 2, 1)),
        Sheep(date(2024, 1, 10), 5, "Texel", date(2022, 9, 7))
    ]
    for animal in animals:
        print(animal)
        print("Age in months:", animal.get_age_in_months())

if __name__ == "__main__":
    main()
