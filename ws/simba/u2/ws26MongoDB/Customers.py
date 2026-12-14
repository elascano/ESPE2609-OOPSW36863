from pymongo import MongoClient

uri = "mongodb+srv://disimba_db_user:########@cluster0.8w9ejcs.mongodb.net/?retryWrites=true&w=majority"

client = MongoClient(uri)

db = client["OOPStore"]
collection = db["Customers"]

for cliente in collection.find():
    print(cliente)

client.close()
