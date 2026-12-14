import { Collection, Db, ObjectId } from 'mongodb';
import { Producto } from '../models/Producto.js';
import { Laptop } from '../models/Laptop.js';
import { Smartphone } from '../models/Smartphone.js';

export class ProductoController {
  private collection: Collection;

  constructor(db: Db) {
    this.collection = db.collection('productos');
  }

  // CREATE: Guarda cualquier subclase de Producto (Polimorfismo)
  public async crearProducto(producto: Producto): Promise<ObjectId> {
    const resultado = await this.collection.insertOne(producto.toDocument());
    producto._id = resultado.insertedId;
    return resultado.insertedId;
  }

  // READ: Devuelve el arreglo de instancias reconstruidas para que la vista web las dibuje
  public async obtenerTodos(): Promise<Producto[]> {
    const documentos = await this.collection.find().toArray();

    return documentos.map((doc) => {
      if (doc.tipo === 'LAPTOP') {
        return new Laptop(doc.nombre, doc.precioBase, doc.ramGB, doc._id);
      } else {
        return new Smartphone(doc.nombre, doc.precioBase, doc.operador, doc._id);
      }
    });
  }

  // UPDATE: Recalcula el precio final polimórficamente y devuelve true si actualizó
  public async actualizarPrecio(id: ObjectId, nuevoPrecioBase: number): Promise<boolean> {
    const doc = await this.collection.findOne({ _id: id });
    if (!doc) return false;

    const producto =
      doc.tipo === 'LAPTOP'
        ? new Laptop(doc.nombre, nuevoPrecioBase, doc.ramGB, doc._id)
        : new Smartphone(doc.nombre, nuevoPrecioBase, doc.operador, doc._id);

    const resultado = await this.collection.updateOne(
      { _id: id },
      { $set: { precioBase: nuevoPrecioBase, precioFinal: producto.calcularPrecioFinal() } }
    );

    return resultado.modifiedCount > 0;
  }

  // DELETE: Elimina por ID y devuelve true si borró el documento
  public async eliminarProducto(id: ObjectId): Promise<boolean> {
    const resultado = await this.collection.deleteOne({ _id: id });
    return resultado.deletedCount > 0;
  }
}