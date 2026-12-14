import { ObjectId } from 'mongodb';
import { Producto } from './Producto.js';

export class Laptop extends Producto {
  constructor(
    nombre: string,
    precioBase: number,
    public ramGB: number,
    id?: ObjectId
  ) {
    super(nombre, precioBase, 'LAPTOP', id);
  }

  // Polimorfismo: Cálculo propio para laptops (+15% impuesto)
  public calcularPrecioFinal(): number {
    return this.precioBase * 1.15;
  }

  public obtenerEspecificaciones(): string {
    return `💻 Laptop: ${this.nombre} | RAM: ${this.ramGB}GB | Precio Final: $${this.calcularPrecioFinal().toFixed(2)}`;
  }

  // Sobrescribimos toDocument para guardar también la RAM en MongoDB
  public override toDocument() {
    return {
      ...super.toDocument(),
      ramGB: this.ramGB
    };
  }
}