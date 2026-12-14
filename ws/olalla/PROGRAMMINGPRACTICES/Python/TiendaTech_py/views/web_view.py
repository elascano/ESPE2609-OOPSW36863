from views.consola_view import ConsolaView


# Hereda de ConsolaView: solo guardamos la salida para la página
class WebView(ConsolaView):
    def __init__(self):
        self.mensaje = ""
        self.productos = []

    def mostrar_mensaje(self, mensaje):
        self.mensaje = mensaje

    def mostrar_inventario(self, productos):
        self.productos = productos
