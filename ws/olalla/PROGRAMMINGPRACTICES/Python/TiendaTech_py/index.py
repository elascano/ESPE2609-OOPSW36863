from http.server import BaseHTTPRequestHandler, ThreadingHTTPServer
from urllib.parse import parse_qs, quote, urlsplit

from bson import ObjectId

from config.database import connect_to_mongodb, disconnect_from_mongodb
from controllers.producto_controller import ProductoController
from models.laptop import Laptop
from models.smartphone import Smartphone
from views import plantillas as html
from views.web_view import WebView

PUERTO = 3000


def numero(texto):
    n = float(texto or 0)
    return int(n) if n.is_integer() else n


def crear_servidor(db):
    class Manejador(BaseHTTPRequestHandler):
        def responder(self, contenido, estado=200):
            self.send_response(estado)
            self.send_header("Content-Type", "text/html; charset=utf-8")
            self.end_headers()
            self.wfile.write(contenido.encode())

        def error(self, err):
            print(err)
            self.responder(html.pagina("Error", "<p>No se pudo completar la operación. Revisa la consola.</p>"), 500)

        def do_GET(self):
            vista = WebView()
            controlador = ProductoController(db, vista)
            url = urlsplit(self.path)
            ruta = url.path
            aviso = parse_qs(url.query).get("msg", [""])[0]
            try:
                if ruta == "/":
                    self.responder(html.pagina("Inicio", html.inicio()))
                elif ruta == "/crear":
                    self.responder(html.pagina("Crear producto", html.formulario_crear()))
                elif ruta == "/listar":  # READ
                    controlador.listar_productos()
                    self.responder(html.pagina("Inventario actual", html.inventario(vista.productos), aviso))
                elif ruta == "/actualizar":
                    controlador.listar_productos()
                    self.responder(html.pagina("Actualizar precio", html.formulario_actualizar(vista.productos)))
                elif ruta == "/eliminar":
                    controlador.listar_productos()
                    self.responder(html.pagina("Eliminar producto", html.formulario_eliminar(vista.productos)))
                else:
                    self.responder(html.pagina("Página no encontrada", ""), 404)
            except Exception as err:
                self.error(err)

        def do_POST(self):
            vista = WebView()
            controlador = ProductoController(db, vista)
            try:
                largo = int(self.headers.get("Content-Length", 0))
                datos = {k: v[0] for k, v in parse_qs(self.rfile.read(largo).decode()).items()}
                precio = numero(datos.get("precio"))
                ruta = urlsplit(self.path).path

                if ruta == "/crear":  # CREATE
                    nombre = datos.get("nombre", "")
                    if datos.get("tipo") == "LAPTOP":
                        producto = Laptop(nombre, precio, numero(datos.get("ramGB")))
                    else:
                        producto = Smartphone(nombre, precio, datos.get("operador") or "Libre")
                    controlador.crear_producto(producto)
                elif ruta == "/actualizar":  # UPDATE
                    controlador.actualizar_precio(ObjectId(datos["id"]), precio)
                elif ruta == "/eliminar":  # DELETE
                    controlador.eliminar_producto(ObjectId(datos["id"]))

                # Redirigir para que al recargar no se repita la operación
                self.send_response(303)
                self.send_header("Location", f"/listar?msg={quote(vista.mensaje)}")
                self.end_headers()
            except Exception as err:
                self.error(err)

    return ThreadingHTTPServer(("", PUERTO), Manejador)


def main():
    db = connect_to_mongodb()
    servidor = crear_servidor(db)
    print(f"🌐 Abre http://localhost:{PUERTO}")
    try:
        servidor.serve_forever()
    except KeyboardInterrupt:
        pass
    finally:
        servidor.server_close()
        disconnect_from_mongodb()


if __name__ == "__main__":
    main()
