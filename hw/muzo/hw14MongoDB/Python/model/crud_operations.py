# @author Lesly Muzo
import os
from pymongo import MongoClient

def get_collection():
    uri=os.getenv("MONGODB_URI")
    if not uri: raise RuntimeError("Set MONGODB_URI environment variable")
    return MongoClient(uri)["cosmetology_db"]["employees"]

def create_employee(data):
    col=get_collection()
    if col.find_one({"id":data["id"]}): return False
    col.insert_one(data); return True

def get_all_employees(): return list(get_collection().find({},{"_id":0}))
def find_employees(field,value): return list(get_collection().find({field:value},{"_id":0}))
def update_employee(employee_id,changes): return get_collection().update_one({"id":employee_id},{"$set":changes}).matched_count
def delete_employee(employee_id): return get_collection().delete_one({"id":employee_id}).deleted_count
