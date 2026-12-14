import { ObjectId } from 'mongodb';

export abstract class Producto {
  public _id?: ObjectId;
  public tipo: string;

  constructor(
    public nombre: string,
    public precioBase: number,
    tipo: string,
    id?: ObjectId
  ) {
    this.tipo = tipo;
    if (id) this._id = id;
  }

  // Método abstracto: cada hijo DEBE implementarlo a su manera (Polimorfismo)
  abstract calcularPrecioFinal(): number;

  // Método abstracto para obtener detalles específicos
  abstract obtenerEspecificaciones(): string;

  // Método común heredado por todos los hijos
  public toDocument() {
    return {
      nombre: this.nombre,
      precioBase: this.precioBase,
      tipo: this.tipo,
      precioFinal: this.calcularPrecioFinal()
    };
  }
}