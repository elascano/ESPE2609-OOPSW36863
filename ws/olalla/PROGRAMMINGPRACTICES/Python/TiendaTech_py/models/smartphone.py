from models.producto import Producto


class Smartphone(Producto):
    def __init__(self, nombre, precio_base, operador, id=None):
        super().__init__(nombre, precio_base, "SMARTPHONE", id)
        self.operador = operador

    # Polimorfismo: Cálculo propio para smartphones (-10% descuento)
    def calcular_precio_final(self):
        return self.precio_base * 0.90

    def obtener_especificaciones(self):
        return f"📱 Smartphone: {self.nombre} | Operador: {self.operador} | Precio Final: ${self.calcular_precio_final():.2f}"

    def to_document(self):
        return {**super().to_document(), "operador": self.operador}
