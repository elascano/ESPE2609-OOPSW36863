import json
import os

from picture import Picture

JSON_FILE = "pictures.json"


class Gallery:
    """Main class: manages the list of pictures and the JSON file."""

    def __init__(self, filename=JSON_FILE):
        self.filename = filename
        self.pictures = self.load_pictures()  # list (ArrayList equivalent)

    def save_pictures(self):
        """Write the list of Picture objects to the JSON file."""
        with open(self.filename, "w", encoding="utf-8") as f:
            json.dump([p.to_dict() for p in self.pictures], f, indent=4, ensure_ascii=False)

    def load_pictures(self):
        """Read the JSON file and return a list of Picture objects."""
        if not os.path.exists(self.filename):
            return []
        with open(self.filename, "r", encoding="utf-8") as f:
            return [Picture.from_dict(d) for d in json.load(f)]

    def ask_picture(self):
        """Ask the user for the data of a new Picture."""
        while True:
            try:
                pic_id = int(input("ID (number, mandatory): "))
            except ValueError:
                print("The ID must be a number.")
                continue
            if any(p.id == pic_id for p in self.pictures):
                print("That ID already exists. Try another one.")
                continue
            break

        title = input("Title: ")
        author = input("Author: ")
        year = input("Year: ")
        return Picture(pic_id, title, author, year)

    def run(self):
        while True:
            print("\n1. Create picture")
            print("2. Show pictures from JSON file")
            print("3. Exit")
            option = input("Choose an option: ")

            if option == "1":
                self.pictures.append(self.ask_picture())
                self.save_pictures()
                print("Picture saved in", self.filename)
            elif option == "2":
                self.pictures = self.load_pictures()
                if not self.pictures:
                    print("No pictures found.")
                for p in self.pictures:
                    print(p)
            elif option == "3":
                break
            else:
                print("Invalid option.")


if __name__ == "__main__":
    Gallery().run()
