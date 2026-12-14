
from pymongo import MongoClient
from pymongo.errors import ConnectionFailure

class Database:
    def __init__(self, uri, db_name):
        self.uri = uri
        self.db_name = db_name

    def connect(self):
        try:
            self.client = MongoClient(self.uri, serverSelectionTimeoutMS=5000)
            self.db = self.client[self.db_name]
            print("Connected to MongoDB")
        except ConnectionFailure as e:
            print(f"Could not connect to MongoDB: {e}")
    
    def disconnect(self):
        if self.client:
            self.client.close()
            print("Disconnected from MongoDB")
    
