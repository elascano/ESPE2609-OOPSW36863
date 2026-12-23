# @author Lesly Muzo
import os
from pymongo import MongoClient

class Client:
    def __init__(self,client_id,name,age,money_spent):
        self.id=client_id; self.name=name; self.age=age; self.money_spent=money_spent
    def to_dict(self):
        return {"id":self.id,"name":self.name,"age":self.age,"moneySpent":self.money_spent}

class MongoManager:
    def __init__(self):
        uri=os.getenv("MONGODB_URI")
        if not uri: raise RuntimeError("Set MONGODB_URI")
        self.client=MongoClient(uri); self.collection=self.client["hw16"]["Python"]
    def create(self,item): self.collection.insert_one(item.to_dict())
    def list_all(self): return list(self.collection.find({},{"_id":0}))
    def update(self,i,name,age,money): return self.collection.update_one({"id":i},{"$set":{"name":name,"age":age,"moneySpent":money}}).matched_count
    def delete(self,i): return self.collection.delete_one({"id":i}).deleted_count
    def close(self): self.client.close()

def main():
    db=MongoManager()
    try:
        while True:
            print("\n1 Create  2 List  3 Update  4 Delete  5 Exit")
            op=input("Option: ")
            if op=="1":
                item=Client(int(input("Id: ")),input("Name: "),int(input("Age: ")),float(input("Money spent: ")))
                db.create(item); print("Saved")
            elif op=="2":
                for item in db.list_all(): print(item)
            elif op=="3":
                i=int(input("Id: ")); print("Updated" if db.update(i,input("Name: "),int(input("Age: ")),float(input("Money spent: "))) else "Not found")
            elif op=="4":
                print("Deleted" if db.delete(int(input("Id: "))) else "Not found")
            elif op=="5": break
            else: print("Invalid option")
    finally: db.close()

if __name__=="__main__": main()
