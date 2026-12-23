# @author Lesly Muzo
import os
from typing import Optional
from fastapi import FastAPI, HTTPException
from pydantic import BaseModel
from pymongo import MongoClient
from bson import ObjectId

uri=os.getenv("MONGODB_URI")
if not uri:
    raise RuntimeError("Define MONGODB_URI before running the application")
client=MongoClient(uri)
collection=client["OOPStore"]["customer"]
app=FastAPI(title="OOP Store Customers")

class Customer(BaseModel):
    name: Optional[str]=None
    age: Optional[int]=None
    moneySpent: Optional[float]=None

def serialize(doc):
    doc["_id"]=str(doc["_id"])
    return doc

@app.get("/customers")
def get_all():
    return [serialize(x) for x in collection.find()]

@app.post("/customers",status_code=201)
def create(data:Customer):
    result=collection.insert_one(data.model_dump(exclude_none=True))
    return serialize(collection.find_one({"_id":result.inserted_id}))

@app.get("/customers/{customer_id}")
def get_one(customer_id:str):
    if not ObjectId.is_valid(customer_id): raise HTTPException(400,"Invalid id")
    item=collection.find_one({"_id":ObjectId(customer_id)})
    if not item: raise HTTPException(404,"Customer not found")
    return serialize(item)

@app.put("/customers/{customer_id}")
def update(customer_id:str,data:Customer):
    if not ObjectId.is_valid(customer_id): raise HTTPException(400,"Invalid id")
    changes=data.model_dump(exclude_none=True)
    item=collection.find_one_and_update({"_id":ObjectId(customer_id)},{"$set":changes},return_document=True)
    if not item: raise HTTPException(404,"Customer not found")
    return serialize(item)

@app.delete("/customers/{customer_id}")
def delete(customer_id:str):
    if not ObjectId.is_valid(customer_id): raise HTTPException(400,"Invalid id")
    result=collection.delete_one({"_id":ObjectId(customer_id)})
    if result.deleted_count==0: raise HTTPException(404,"Customer not found")
    return {"message":"Customer deleted"}
