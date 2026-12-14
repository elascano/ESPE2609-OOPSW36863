from models.laptop import Laptop
from models.smartphone import Smartphone


class ProductoController:
    def __init__(self, db, view):
        self.collection = db["productos"]
        self.view = view

    # CREATE
    def crear_producto(self, producto):
        resultado = self.collection.insert_one(producto.to_document())
        producto._id = resultado.inserted_id
        self.view.mostrar_mensaje(f"Producto '{producto.nombre}' guardado con ID: {resultado.inserted_id}")
        return resultado.inserted_id

    # READ (Reconstruye objetos polimórficos desde documentos planos de Mongo)
    def listar_productos(self):
        productos = []
        for doc in self.collection.find():
            if doc.get("tipo") == "LAPTOP":
                productos.append(Laptop(doc.get("nombre"), doc.get("precioBase"), doc.get("ramGB"), doc["_id"]))
            else:
                productos.append(Smartphone(doc.get("nombre"), doc.get("precioBase"), doc.get("operador"), doc["_id"]))
        self.view.mostrar_inventario(productos)

    # UPDATE
    def actualizar_precio(self, id, nuevo_precio_base):
        doc = self.collection.find_one({"_id": id})
        if not doc:
            self.view.mostrar_mensaje("Producto no encontrado para actualizar.")
            return

        # Instanciamos para recalcular el precioFinal polimórficamente
        if doc.get("tipo") == "LAPTOP":
            producto = Laptop(doc.get("nombre"), nuevo_precio_base, doc.get("ramGB"), doc["_id"])
        else:
            producto = Smartphone(doc.get("nombre"), nuevo_precio_base, doc.get("operador"), doc["_id"])

        self.collection.update_one(
            {"_id": id},
            {"$set": {"precioBase": nuevo_precio_base, "precioFinal": producto.calcular_precio_final()}},
        )
        self.view.mostrar_mensaje(f"Precio actualizado para '{doc.get('nombre')}'.")

    # DELETE
    def eliminar_producto(self, id):
        self.collection.delete_one({"_id": id})
        self.view.mostrar_mensaje(f"Producto con ID {id} eliminado.")
