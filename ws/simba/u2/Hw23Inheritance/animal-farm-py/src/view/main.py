from datetime import date
from src.controller.farm_controller import FarmController
from src.model.chicken import Chicken
from src.model.cow import Cow
from src.model.sheep import Sheep


def parse_date(text: str) -> date:
    try:
        return date.fromisoformat(text.strip())
    except ValueError:
        print("Invalid date format. Using today's date instead.")
        return date.today()


def parse_bool(text: str) -> bool:
    return text.strip().lower() in ("true", "yes", "y", "1")


def prompt_base_data() -> tuple[int, str, date]:
    animal_id = int(input("ID: "))
    breed = input("Breed: ").strip()
    born_on_date = parse_date(input("Born on date (YYYY-MM-DD): "))
    return animal_id, breed, born_on_date


def run() -> None:
    farm = FarmController()
    option = ""

    while option != "7":
        print("\n=== ANIMAL FARM (Python) ===")
        print("1. Add Chicken")
        print("2. Add Cow")
        print("3. Add Sheep")
        print("4. List all animals")
        print("5. Milk Cow (by ID)")
        print("6. Shear Sheep (by ID)")
        print("7. Exit")

        option = input("Select an option: ").strip()

        if option == "1":
            animal_id, breed, born_on_date = prompt_base_data()
            is_molting = parse_bool(input("Is it molting? (yes/no): "))
            eggs_per_month = int(input("Eggs per month: "))
            is_meat = parse_bool(input("Is it for meat? (yes/no): "))

            farm.add_animal(Chicken(animal_id, breed, born_on_date, is_molting, eggs_per_month, is_meat))
            print("Chicken registered successfully.")

        elif option == "2":
            animal_id, breed, born_on_date = prompt_base_data()
            is_producing_milk = parse_bool(input("Is it producing milk? (yes/no): "))
            liters_per_week = float(input("Liters of milk per week: "))

            farm.add_animal(Cow(animal_id, breed, born_on_date, is_producing_milk, liters_per_week))
            print("Cow registered successfully.")

        elif option == "3":
            animal_id, breed, born_on_date = prompt_base_data()
            last_shearing = parse_date(input("Last shearing date (YYYY-MM-DD): "))
            wool_weight_kg = float(input("Wool weight (kg): "))
            is_ready_to_shear = parse_bool(input("Is it ready to shear? (yes/no): "))

            farm.add_animal(Sheep(animal_id, breed, born_on_date, last_shearing, wool_weight_kg, is_ready_to_shear))
            print("Sheep registered successfully.")

        elif option == "4":
            print("\n--- Animal List ---")
            animals = farm.get_all_animals()
            if not animals:
                print("No animals registered yet.")
            else:
                for animal in animals:
                    print(animal.get_summary())

        elif option == "5":
            animal_id = int(input("Enter the cow's ID: "))
            print(farm.milk_cow_by_id(animal_id))

        elif option == "6":
            animal_id = int(input("Enter the sheep's ID: "))
            print(farm.shear_sheep_by_id(animal_id))

        elif option == "7":
            print("Exiting...")

        else:
            print("Invalid option.")


if __name__ == "__main__":
    run()