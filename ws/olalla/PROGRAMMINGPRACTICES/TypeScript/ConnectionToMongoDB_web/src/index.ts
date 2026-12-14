import { createServer } from 'node:http';
import type { IncomingMessage, ServerResponse } from 'node:http';
import { ObjectId } from 'mongodb';
import { connectToMongoDB, disconnectFromMongoDB } from './config/database.js';
import { ProductoController } from './controllers/ProductoController.js';
import { WebView } from './views/WebView.js';
import { Laptop } from './models/Laptop.js';
import { Smartphone } from './models/Smartphone.js';
import * as html from './views/plantillas.js';

const PUERTO = 3000;

// Lee los datos enviados por un formulario HTML
async function leerFormulario(req: IncomingMessage): Promise<URLSearchParams> {
  let cuerpo = '';
  for await (const parte of req) cuerpo += parte;
  return new URLSearchParams(cuerpo);
}

function responder(res: ServerResponse, contenido: string, estado = 200) {
  res.writeHead(estado, { 'Content-Type': 'text/html; charset=utf-8' });
  res.end(contenido);
}

async function main() {
  // 1. Conectar a MongoDB Atlas
  const db = await connectToMongoDB();

  const servidor = createServer(async (req, res) => {
    // 2. Inicializar Vista y Controlador (MVC) en cada petición
    const vista = new WebView();
    const controlador = new ProductoController(db, vista);
    const url = new URL(req.url ?? '/', 'http://localhost');
    const ruta = url.pathname;
    const aviso = url.searchParams.get('msg') ?? '';

    try {
      if (req.method === 'POST') {
        const datos = await leerFormulario(req);
        const precio = Number(datos.get('precio'));

        if (ruta === '/crear') {
          // CREATE
          const nombre = datos.get('nombre') ?? '';
          const producto = datos.get('tipo') === 'LAPTOP'
            ? new Laptop(nombre, precio, Number(datos.get('ramGB')))
            : new Smartphone(nombre, precio, datos.get('operador') || 'Libre');
          await controlador.crearProducto(producto);
        } else if (ruta === '/actualizar') {
          // UPDATE
          await controlador.actualizarPrecio(new ObjectId(datos.get('id')!), precio);
        } else if (ruta === '/eliminar') {
          // DELETE
          await controlador.eliminarProducto(new ObjectId(datos.get('id')!));
        }

        // Redirigir para que al recargar no se repita la operación
        res.writeHead(303, { Location: `/listar?msg=${encodeURIComponent(vista.mensaje)}` });
        res.end();
        return;
      }

      if (ruta === '/') {
        responder(res, html.pagina('Inicio', html.inicio()));
      } else if (ruta === '/crear') {
        responder(res, html.pagina('Crear producto', html.formularioCrear()));
      } else if (ruta === '/listar') {
        // READ
        await controlador.listarProductos();
        responder(res, html.pagina('Inventario actual', html.inventario(vista.productos), aviso));
      } else if (ruta === '/actualizar') {
        await controlador.listarProductos();
        responder(res, html.pagina('Actualizar precio', html.formularioActualizar(vista.productos)));
      } else if (ruta === '/eliminar') {
        await controlador.listarProductos();
        responder(res, html.pagina('Eliminar producto', html.formularioEliminar(vista.productos)));
      } else {
        responder(res, html.pagina('Página no encontrada', ''), 404);
      }
    } catch (err) {
      console.error(err);
      responder(res, html.pagina('Error', '<p>No se pudo completar la operación. Revisa la consola.</p>'), 500);
    }
  });

  servidor.listen(PUERTO, () => console.log(`🌐 Abre http://localhost:${PUERTO}`));

  // 3. Cerrar conexión al detener el servidor (Ctrl + C)
  process.on('SIGINT', async () => {
    await disconnectFromMongoDB();
    process.exit(0);
  });
}

main();
