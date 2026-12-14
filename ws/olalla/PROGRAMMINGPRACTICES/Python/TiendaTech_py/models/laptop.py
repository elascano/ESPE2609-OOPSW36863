from models.producto import Producto


class Laptop(Producto):
    def __init__(self, nombre, precio_base, ram_gb, id=None):
        super().__init__(nombre, precio_base, "LAPTOP", id)
        self.ram_gb = ram_gb

    # Polimorfismo: Cálculo propio para laptops (+15% impuesto)
    def calcular_precio_final(self):
        return self.precio_base * 1.15

    def obtener_especificaciones(self):
        return f"💻 Laptop: {self.nombre} | RAM: {self.ram_gb}GB | Precio Final: ${self.calcular_precio_final():.2f}"

    def to_document(self):
        return {**super().to_document(), "ramGB": self.ram_gb}
