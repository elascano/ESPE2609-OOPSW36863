from flask import Flask, jsonify
from pymongo import MongoClient

app = Flask(__name__)

client = MongoClient("mongodb+srv://disimba_db_user:ejYCuhCKC2DZHRzs@cluster0.8w9ejcs.mongodb.net/")
db = client["OOPStore"]
customers_collection = db["Customers"]


@app.route("/computerstore/customers", methods=["GET"])
def get_all_customers():
    try:
        customers = list(customers_collection.find({}, {"_id": 0}))
        return jsonify(customers)
    except Exception as e:
        return jsonify({"message": str(e)}), 500


@app.route("/computerstore/customer/<int:customer_id>", methods=["GET"])
def get_customer_by_id(customer_id: int):
    try:
        customer = customers_collection.find_one({"id": customer_id}, {"_id": 0})
        if customer is None:
            return jsonify({"status": 404, "message": "Customer not found"}), 404
        return jsonify(customer)
    except Exception as e:
        return jsonify({"message": str(e)}), 500


if __name__ == "__main__":
    print("Danilo's Computers Store Server is running at http://localhost:3019/computerstore/customers")
    app.run(port=3019, debug=True)