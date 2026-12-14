import { ConsolaView } from './ConsolaView.js';
import { Producto } from '../models/Producto.js';

// Hereda de ConsolaView: el controlador no cambia, solo guardamos la salida para la página
export class WebView extends ConsolaView {
  public mensaje = '';
  public productos: Producto[] = [];

  public override mostrarMensaje(mensaje: string): void {
    this.mensaje = mensaje;
  }

  public override mostrarInventario(productos: Producto[]): void {
    this.productos = productos;
  }
}
