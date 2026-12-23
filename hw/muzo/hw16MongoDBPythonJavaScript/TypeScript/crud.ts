// @author Lesly Muzo
import "dotenv/config";
import {MongoClient,Collection} from "mongodb";
import * as readline from "readline/promises";
import {stdin as input,stdout as output} from "process";

interface ClientDoc {id:number;name:string;age:number;moneySpent:number;}
class Client {
 constructor(public id:number,public name:string,public age:number,public moneySpent:number){}
 toDocument():ClientDoc{return {id:this.id,name:this.name,age:this.age,moneySpent:this.moneySpent};}
}
class MongoManager {
 private client:MongoClient;
 private collection:Collection<ClientDoc>;
 constructor(uri:string){this.client=new MongoClient(uri);this.collection=this.client.db("hw16").collection<ClientDoc>("TypeScript");}
 async connect(){await this.client.connect();}
 async create(c:Client){await this.collection.insertOne(c.toDocument());}
 async list(){return this.collection.find({}, {projection:{_id:0}}).toArray();}
 async update(id:number,name:string,age:number,moneySpent:number){return (await this.collection.updateOne({id},{$set:{name,age,moneySpent}})).matchedCount;}
 async delete(id:number){return (await this.collection.deleteOne({id})).deletedCount;}
 async close(){await this.client.close();}
}
async function main(){
 const uri=process.env.MONGODB_URI;if(!uri)throw new Error("Set MONGODB_URI in environment");
 const db=new MongoManager(uri),rl=readline.createInterface({input,output});
 await db.connect();
 try{
  let op="";
  while(op!=="5"){
   console.log("\n1 Create  2 List  3 Update  4 Delete  5 Exit");
   op=(await rl.question("Option: ")).trim();
   if(op==="1"){const id=Number(await rl.question("Id: ")),name=await rl.question("Name: "),age=Number(await rl.question("Age: ")),money=Number(await rl.question("Money spent: "));await db.create(new Client(id,name,age,money));console.log("Saved");}
   else if(op==="2") console.log(await db.list());
   else if(op==="3"){const id=Number(await rl.question("Id: ")),name=await rl.question("Name: "),age=Number(await rl.question("Age: ")),money=Number(await rl.question("Money spent: "));console.log(await db.update(id,name,age,money)?"Updated":"Not found");}
   else if(op==="4") console.log(await db.delete(Number(await rl.question("Id: ")))?"Deleted":"Not found");
   else if(op!=="5") console.log("Invalid option");
  }
 }finally{rl.close();await db.close();}
}
main().catch(console.error);
