import { ObjectId } from 'mongodb';
import { Producto } from './Producto.js';

export class Smartphone extends Producto {
  constructor(
    nombre: string,
    precioBase: number,
    public operador: string,
    id?: ObjectId
  ) {
    super(nombre, precioBase, 'SMARTPHONE', id);
  }

  // Polimorfismo: Cálculo propio para smartphones (-10% descuento)
  public calcularPrecioFinal(): number {
    return this.precioBase * 0.90;
  }

  public obtenerEspecificaciones(): string {
    return `📱 Smartphone: ${this.nombre} | Operador: ${this.operador} | Precio Final: $${this.calcularPrecioFinal().toFixed(2)}`;
  }

  public override toDocument() {
    return {
      ...super.toDocument(),
      operador: this.operador
    };
  }
}