# Mateo's port 3006  (port de index.js + models/customer.js + routes/customerRoutes.js)
import os
from typing import Optional

import uvicorn
from bson import ObjectId
from bson.errors import InvalidId
from fastapi import APIRouter, FastAPI, HTTPException
from pydantic import BaseModel
from pymongo import MongoClient, ReturnDocument

PORT = 3006
# Define la variable de entorno MONGODB_URI con tu cadena de conexión de Atlas
MONGODB_URI = os.environ["MONGODB_URI"]

client = MongoClient(MONGODB_URI)
db = client["OOPStore"]
customers = db["customer"]  # { collection: "customer" } del schema


class Customer(BaseModel):
    """Equivalente al customerSchema de Mongoose (todos los campos opcionales)."""
    id: Optional[float] = None
    name: Optional[str] = None
    age: Optional[float] = None
    moneySpent: Optional[float] = None


def serialize(doc: dict) -> dict:
    doc["_id"] = str(doc["_id"])
    return doc


def to_object_id(value: str) -> ObjectId:
    try:
        return ObjectId(value)
    except (InvalidId, TypeError):
        raise HTTPException(status_code=400, detail="Invalid customer id")


router = APIRouter(prefix="/OOPStore")


# Get all Customers
@router.get("/customer")
def get_customers():
    try:
        return [serialize(d) for d in customers.find()]
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


# Create a Customer
@router.post("/customer", status_code=201)
def create_customer(customer: Customer):
    try:
        data = customer.model_dump(exclude_none=True)
        result = customers.insert_one(data)
        data["_id"] = str(result.inserted_id)
        return data
    except Exception as e:
        raise HTTPException(status_code=400, detail=str(e))


# Update a Customer
@router.put("/customer/{customer_id}")
def update_customer(customer_id: str, customer: Customer):
    oid = to_object_id(customer_id)
    changes = customer.model_dump(exclude_none=True)
    try:
        if changes:
            updated = customers.find_one_and_update(
                {"_id": oid}, {"$set": changes}, return_document=ReturnDocument.AFTER
            )
        else:
            updated = customers.find_one({"_id": oid})
    except Exception as e:
        raise HTTPException(status_code=400, detail=str(e))
    if not updated:
        raise HTTPException(status_code=404, detail="Customer not found")
    return serialize(updated)


# Delete a Customer
@router.delete("/customer/{customer_id}")
def delete_customer(customer_id: str):
    oid = to_object_id(customer_id)
    try:
        deleted = customers.find_one_and_delete({"_id": oid})
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))
    if not deleted:
        raise HTTPException(status_code=404, detail="Customer not found")
    return {"message": "Customer deleted"}


app = FastAPI(title="Mateo's Computers Store")
app.include_router(router)


@app.on_event("startup")
def on_startup():
    client.admin.command("ping")
    print("System connected to Mateo's Database")
    print(f"Mateo's Computers Store Server is running on port --> {PORT}")


if __name__ == "__main__":
    uvicorn.run(app, host="0.0.0.0", port=PORT)
