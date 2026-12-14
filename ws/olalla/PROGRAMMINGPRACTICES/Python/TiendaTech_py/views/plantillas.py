from html import escape


def pagina(titulo, contenido, mensaje=""):
    aviso = f"<p><b>{escape(mensaje)}</b></p>" if mensaje else ""
    return f"""<!doctype html>
<html lang="es"><head><meta charset="utf-8"><title>{titulo}</title></head><body>
<a href="/">Inicio</a> | <a href="/crear">Crear</a> | <a href="/listar">Listar</a> | <a href="/actualizar">Actualizar</a> | <a href="/eliminar">Eliminar</a>
<hr><h2>{titulo}</h2>{aviso}{contenido}</body></html>"""


def inicio():
    return "<p>Elige una opción del menú.</p>"


def formulario_crear():
    return """<form method="post" action="/crear">
<p>Tipo: <select name="tipo"><option value="LAPTOP">Laptop</option><option value="SMARTPHONE">Smartphone</option></select></p>
<p>Nombre: <input name="nombre" required></p>
<p>Precio base: <input name="precio" type="number" min="0" step="0.01" required></p>
<p>RAM en GB (laptop): <input name="ramGB" type="number" min="1"></p>
<p>Operador (smartphone): <input name="operador"></p>
<button>Guardar</button></form>"""


def inventario(productos):
    if not productos:
        return "<p>No hay productos registrados.</p>"
    filas = "".join(f"<li>{escape(p.obtener_especificaciones())} (ID: {p._id})</li>" for p in productos)
    return f"<ul>{filas}</ul>"


def _selector(productos):
    opciones = "".join(f'<option value="{p._id}">{escape(str(p.nombre))} ({p._id})</option>' for p in productos)
    return f'<p>Producto: <select name="id">{opciones}</select></p>'


def formulario_actualizar(productos):
    if not productos:
        return inventario(productos)
    return f"""<form method="post" action="/actualizar">{_selector(productos)}
<p>Nuevo precio base: <input name="precio" type="number" min="0" step="0.01" required></p>
<button>Actualizar</button></form>"""


def formulario_eliminar(productos):
    if not productos:
        return inventario(productos)
    return f'<form method="post" action="/eliminar">{_selector(productos)}<button>Eliminar</button></form>'
