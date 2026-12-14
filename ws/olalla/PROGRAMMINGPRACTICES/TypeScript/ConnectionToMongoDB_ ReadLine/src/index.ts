import * as readline from 'node:readline/promises';
import { stdin as input, stdout as output } from 'node:process';
import { ObjectId } from 'mongodb';
import { connectToMongoDB, disconnectFromMongoDB } from './config/database';
import { ProductoController } from './controllers/ProductoController';
import { ConsolaView } from './views/ConsolaView';
import { Laptop } from './models/Laptop';
import { Smartphone } from './models/Smartphone';

async function main() {
  const db = await connectToMongoDB();
  const vista = new ConsolaView();
  const controlador = new ProductoController(db, vista);

  // Inicializamos la interfaz de lectura en consola
  const rl = readline.createInterface({ input, output });
  let salir = false;

  try {
    while (!salir) {
      console.log('\n====================================');
      console.log('   GESTIÓN DE INVENTARIO (MVC)      ');
      console.log('====================================');
      console.log('1. Crear Laptop');
      console.log('2. Crear Smartphone');
      console.log('3. Listar Inventario (READ)');
      console.log('4. Actualizar Precio (UPDATE)');
      console.log('5. Eliminar Producto (DELETE)');
      console.log('6. Salir');
      console.log('====================================');

      const opcion = await rl.question('👉 Elige una opción (1-6): ');

      switch (opcion.trim()) {
        case '1': {
          const nombre = await rl.question('Nombre de la Laptop: ');
          const precio = parseFloat(await rl.question('Precio base ($): '));
          const ram = parseInt(await rl.question('Memoria RAM (GB): '), 10);

          if (isNaN(precio) || isNaN(ram)) {
            vista.mostrarMensaje('Error: Precio o RAM inválidos.');
            break;
          }

          const laptop = new Laptop(nombre, precio, ram);
          await controlador.crearProducto(laptop);
          break;
        }

        case '2': {
          const nombre = await rl.question('Nombre del Smartphone: ');
          const precio = parseFloat(await rl.question('Precio base ($): '));
          const operador = await rl.question('Operador (ej. Libre, Claro, Movistar): ');

          if (isNaN(precio)) {
            vista.mostrarMensaje('Error: El precio debe ser un número.');
            break;
          }

          const phone = new Smartphone(nombre, precio, operador);
          await controlador.crearProducto(phone);
          break;
        }

        case '3': {
          await controlador.listarProductos();
          break;
        }

        case '4': {
          const idStr = await rl.question('ID del producto a actualizar: ');
          if (!ObjectId.isValid(idStr.trim())) {
            vista.mostrarMensaje('Error: El ID ingresado no tiene un formato válido de MongoDB.');
            break;
          }

          const nuevoPrecio = parseFloat(await rl.question('Nuevo precio base ($): '));
          if (isNaN(nuevoPrecio)) {
            vista.mostrarMensaje('Error: El precio debe ser un número.');
            break;
          }

          await controlador.actualizarPrecio(new ObjectId(idStr.trim()), nuevoPrecio);
          break;
        }

        case '5': {
          const idStr = await rl.question('ID del producto a eliminar: ');
          if (!ObjectId.isValid(idStr.trim())) {
            vista.mostrarMensaje('Error: El ID ingresado no tiene un formato válido de MongoDB.');
            break;
          }

          await controlador.eliminarProducto(new ObjectId(idStr.trim()));
          break;
        }

        case '6': {
          salir = true;
          console.log('Saliendo del sistema...');
          break;
        }

        default: {
          vista.mostrarMensaje('Opción no válida. Intenta del 1 al 6.');
        }
      }
    }
  } finally {
    // Cerramos tanto el lector de consola como la conexión a MongoDB Atlas
    rl.close();
    await disconnectFromMongoDB();
  }
}

main();