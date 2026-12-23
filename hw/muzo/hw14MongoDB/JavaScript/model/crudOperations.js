// @author Lesly Muzo
const {MongoClient}=require("mongodb");
let client, collection;
async function connect(){
  const uri=process.env.MONGODB_URI;
  if(!uri) throw new Error("Set MONGODB_URI");
  client=new MongoClient(uri); await client.connect();
  collection=client.db("cosmetology_db").collection("employees");
}
async function close(){if(client) await client.close();}
async function createEmployee(data){
  if(await collection.findOne({id:data.id})) return false;
  await collection.insertOne(data); return true;
}
async function getAllEmployees(){return collection.find({}, {projection:{_id:0}}).toArray();}
async function findEmployees(field,value){return collection.find({[field]:value},{projection:{_id:0}}).toArray();}
async function updateEmployee(id,changes){return (await collection.updateOne({id},{$set:changes})).matchedCount;}
async function deleteEmployee(id){return (await collection.deleteOne({id})).deletedCount;}
module.exports={connect,close,createEmployee,getAllEmployees,findEmployees,updateEmployee,deleteEmployee};
