import os
from dotenv import load_dotenv
from pymongo import MongoClient

load_dotenv()

class Client:
    def __init__(self, id, description, size, piso,price):
        self.id = id
        self.description = description
        self.size = size
        self.piso = piso
        self.price= self.price
    
    def to_dict(self):
        return {
            "id": self.id,
            "description": self.description,
            "size": self.size,
            "psio": self.piso,
            "price":self.price
        }
        
class MongoManager:
    def __init__(self, uri, db_name, collection_name):
        self.client = MongoClient(uri)
        self.db = self.client[db_name]
        self.collection = self.db[collection_name]
        
    def close(self):
        self.client.close()
        print("Connection closed")
    
    def create(self, client):
        self.collection.insert_one(client.to_dict())
        print(f"Saved: {client.name} (ID: {client.id})")
        
    def list_all(self):
        data = list(self.collection.find({}, {"_id": 0}))
        print("\nClient List:")
        if not data:
            print("No records found")
            return
        for item in data:
            print(f"ID: {item['id']} | Name: {item['name']} | Age: {item['age']} | Money Spent: {item['moneySpent']}")
            
    def update(self, client_id, new_name, new_age, new_money_spent):
        result = self.collection.update_one(
            {"id": client_id},
            {"$set": {
                "name": new_name,
                "age": new_age,
                "moneySpent": new_money_spent
            }}
        )
        if result.matched_count == 1:
            print(f"Updated record with ID {client_id}")
        else:
            print(f"No record found with ID {client_id}")

    def delete(self, client_id):
        result = self.collection.delete_one({"id": client_id})
        if result.deleted_count == 1:
            print(f"Deleted record with ID {client_id}")
        else:
            print(f"No record found with ID {client_id}")


def main():
    uri = os.getenv("MONGO_URI")
    manager = MongoManager(uri, "hw16", "Python")

    try:
        print("Connected to MongoDB")
        option = ""

        while option != "5":
            print("\n--- MENU (PYTHON) ---")
            print("1. Create client")
            print("2. List clients")
            print("3. Update client")
            print("4. Delete client")
            print("5. Exit")

            option = input("Choose an option: ")

            if option == "1":
                client_id = int(input("ID: "))
                name = input("Name: ")
                age = int(input("Age: "))
                money_spent = float(input("Money spent: "))

                new_client = Client(client_id, name, age, money_spent)
                manager.create(new_client)

            elif option == "2":
                manager.list_all()

            elif option == "3":
                client_id = int(input("Enter ID to update: "))
                new_name = input("New Name: ")
                new_age = int(input("New Age: "))
                new_money_spent = float(input("New Money spent: "))
                manager.update(client_id, new_name, new_age, new_money_spent)

            elif option == "4":
                client_id = int(input("Enter ID to delete: "))
                manager.delete(client_id)

            elif option != "5":
                print("Invalid option")

    except Exception as error:
        print("Error:", error)
    finally:
        manager.close()


if __name__ == "__main__":
    main()
        