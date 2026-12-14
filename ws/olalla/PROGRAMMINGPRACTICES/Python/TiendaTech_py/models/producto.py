from abc import ABC, abstractmethod


class Producto(ABC):
    def __init__(self, nombre, precio_base, tipo, id=None):
        self.nombre = nombre
        self.precio_base = precio_base
        self.tipo = tipo
        self._id = id

    # Método abstracto: cada hijo DEBE implementarlo a su manera (Polimorfismo)
    @abstractmethod
    def calcular_precio_final(self):
        pass

    # Método abstracto para obtener detalles específicos
    @abstractmethod
    def obtener_especificaciones(self):
        pass

    # Método común heredado por todos los hijos
    def to_document(self):
        return {
            "nombre": self.nombre,
            "precioBase": self.precio_base,
            "tipo": self.tipo,
            "precioFinal": self.calcular_precio_final(),
        }
