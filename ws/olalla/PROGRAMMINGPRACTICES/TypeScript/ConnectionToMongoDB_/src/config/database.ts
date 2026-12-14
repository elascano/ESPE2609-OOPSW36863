import { MongoClient, Db } from 'mongodb';

// Reemplaza <db_password> con tu contraseña real de Atlas
const uri = "mongodb+srv://jaolalla_db_user:OOP@cluster0.qzrdwnw.mongodb.net/";
const client = new MongoClient(uri);

export async function connectToMongoDB(): Promise<Db> {
  try {
    await client.connect();
    console.log("✅ Conectado exitosamente a MongoDB Atlas!");
    return client.db("tienda_tech_mvc");
  } catch (err) {
    console.error("❌ Error conectando a MongoDB:", err);
    process.exit(1);
  }
}

export async function disconnectFromMongoDB(): Promise<void> {
  await client.close();
  console.log("🔌 Conexión a MongoDB cerrada.");
}