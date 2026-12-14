import sys
from pymongo import MongoClient

# Reemplaza <db_password> con tu contraseña real de Atlas
uri = "mongodb+srv://jaolalla_db_user:OOP@cluster0.qzrdwnw.mongodb.net/"
client = None


def connect_to_mongodb():
    global client
    try:
        client = MongoClient(uri)
        client.admin.command("ping")
        print("✅ Conectado exitosamente a MongoDB Atlas!")
        return client["tienda_tech_mvc"]
    except Exception as err:
        print("❌ Error conectando a MongoDB:", err)
        sys.exit(1)


def disconnect_from_mongodb():
    client.close()
    print("🔌 Conexión a MongoDB cerrada.")
