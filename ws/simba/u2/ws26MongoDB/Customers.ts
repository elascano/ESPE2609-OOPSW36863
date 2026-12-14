import { MongoClient } from 'mongodb';

const uri = "mongodb+srv://disimba_db_user:###########@cluster0.8w9ejcs.mongodb.net/?retryWrites=true&w=majority";

interface Customer {
  id: number;
  nombre: string;
  moneySpent: number;
}

async function main() {
  const client = new MongoClient(uri);

  try {
    await client.connect();

    const db = client.db("OOPStore");
    const collection = db.collection<Customer>("Customers");

    const clientes = await collection.find({}).toArray();
    console.log(clientes);

  } finally {
    await client.close();
  }
}

main().catch(console.error);
