import { Producto } from '../models/Producto.js';

export class ConsolaView {
  public mostrarMensaje(mensaje: string): void {
    console.log(`\n[INFO]: ${mensaje}`);
  }

  // Polimorfismo en acción: recibe un array de la clase padre 'Producto'
  // y llama a 'obtenerEspecificaciones()' ejecutando la versión de cada hijo.
  public mostrarInventario(productos: Producto[]): void {
    console.log("\n=== INVENTARIO ACTUAL ===");
    if (productos.length === 0) {
      console.log("No hay productos registrados.");
      return;
    }
    productos.forEach((prod) => {
      console.log(`ID: ${prod._id} -> ${prod.obtenerEspecificaciones()}`);
    });
    console.log("=========================\n");
  }
}