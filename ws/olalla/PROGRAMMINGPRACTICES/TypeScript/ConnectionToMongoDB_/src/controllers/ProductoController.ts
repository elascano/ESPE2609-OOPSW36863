import { Collection, Db, ObjectId } from 'mongodb';
import { Producto } from '../models/Producto.js';
import { Laptop } from '../models/Laptop.js';
import { Smartphone } from '../models/Smartphone.js';
import { ConsolaView } from '../views/ConsolaView.js';

export class ProductoController {
  private collection: Collection;
  private view: ConsolaView;

  constructor(db: Db, view: ConsolaView) {
    this.collection = db.collection('productos');
    this.view = view;
  }

  // CREATE
  public async crearProducto(producto: Producto): Promise<ObjectId> {
    const resultado = await this.collection.insertOne(producto.toDocument());
    producto._id = resultado.insertedId;
    this.view.mostrarMensaje(`Producto '${producto.nombre}' guardado con ID: ${resultado.insertedId}`);
    return resultado.insertedId;
  }

  // READ (Reconstruye objetos polimórficos desde documentos planos de Mongo)
  public async listarProductos(): Promise<void> {
    const documentos = await this.collection.find().toArray();
    
    const productos: Producto[] = documentos.map((doc) => {
      if (doc.tipo === 'LAPTOP') {
        return new Laptop(doc.nombre, doc.precioBase, doc.ramGB, doc._id);
      } else {
        return new Smartphone(doc.nombre, doc.precioBase, doc.operador, doc._id);
      }
    });

    this.view.mostrarInventario(productos);
  }

  // UPDATE
  public async actualizarPrecio(id: ObjectId, nuevoPrecioBase: number): Promise<void> {
    const doc = await this.collection.findOne({ _id: id });
    if (!doc) {
      this.view.mostrarMensaje("Producto no encontrado para actualizar.");
      return;
    }

    // Instanciamos para recalcular el precioFinal polimórficamente
    const producto = doc.tipo === 'LAPTOP'
      ? new Laptop(doc.nombre, nuevoPrecioBase, doc.ramGB, doc._id)
      : new Smartphone(doc.nombre, nuevoPrecioBase, doc.operador, doc._id);

    await this.collection.updateOne(
      { _id: id },
      { $set: { precioBase: nuevoPrecioBase, precioFinal: producto.calcularPrecioFinal() } }
    );
    this.view.mostrarMensaje(`Precio actualizado para '${doc.nombre}'.`);
  }

  // DELETE
  public async eliminarProducto(id: ObjectId): Promise<void> {
    await this.collection.deleteOne({ _id: id });
    this.view.mostrarMensaje(`Producto con ID ${id} eliminado.`);
  }
}