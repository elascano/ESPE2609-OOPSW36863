import { connectToMongoDB, disconnectFromMongoDB } from './config/database.js';
import { ProductoController } from './controllers/ProductoController.js';
import { ConsolaView } from './views/ConsolaView.js';
import { Laptop } from './models/Laptop.js';
import { Smartphone } from './models/Smartphone.js';

async function main() {
  // 1. Conectar a MongoDB Atlas
  const db = await connectToMongoDB();

  // 2. Inicializar Vista y Controlador (MVC)
  const vista = new ConsolaView();
  const controlador = new ProductoController(db, vista);

  try {
    // 3. CREATE: Instanciar clases hijas (Herencia)
    const macbook = new Laptop("MacBook Pro M3", 2000, 16);
    const galaxy = new Smartphone("Samsung Galaxy S24", 1000, "Libre");

    const idLaptop = await controlador.crearProducto(macbook);
    const idPhone = await controlador.crearProducto(galaxy);

    // 4. READ: Listar aplicando Polimorfismo
    await controlador.listarProductos();

    // 5. UPDATE: Modificar precio y recalcular automáticamente
    await controlador.actualizarPrecio(idLaptop, 1800);
    await controlador.listarProductos();

    // 6. DELETE: Eliminar un registro
    await controlador.eliminarProducto(idPhone);
    await controlador.listarProductos();

  } finally {
    // 7. Cerrar conexión al finalizar
    await disconnectFromMongoDB();
  }
}

main();