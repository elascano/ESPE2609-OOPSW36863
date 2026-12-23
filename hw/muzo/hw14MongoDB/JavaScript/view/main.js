// @author Lesly Muzo
const readline=require("readline/promises");
const crud=require("../model/crudOperations");
const rl=readline.createInterface({input:process.stdin,output:process.stdout});
async function main(){
 await crud.connect();
 try{
  let op="";
  while(op!=="0"){
   console.log("\n1 Create  2 List  3 Search  4 Update  5 Delete  0 Exit");
   op=(await rl.question("Option: ")).trim();
   if(op==="1"){
    const id=Number(await rl.question("Id: "));
    const name=await rl.question("Name: ");
    const age=Number(await rl.question("Age: "));
    const job=await rl.question("Job: ");
    const salary=Number(await rl.question("Salary: "));
    if(!Number.isFinite(id+age+salary)){console.log("Invalid numbers");continue;}
    console.log(await crud.createEmployee({id,name,age,job,salary})?"Created":"ID already exists");
   }else if(op==="2") console.log(await crud.getAllEmployees());
   else if(op==="3"){
    const field=await rl.question("Field (id/name/age/job/salary): ");
    if(!["id","name","age","job","salary"].includes(field)){console.log("Invalid field");continue;}
    let value=await rl.question("Value: ");
    if(["id","age","salary"].includes(field)) value=Number(value);
    console.log(await crud.findEmployees(field,value));
   }else if(op==="4"){
    const id=Number(await rl.question("Id: "));
    const field=await rl.question("Field (name/age/job/salary): ");
    if(!["name","age","job","salary"].includes(field)){console.log("Invalid field");continue;}
    let value=await rl.question("New value: ");
    if(["age","salary"].includes(field)) value=Number(value);
    console.log(await crud.updateEmployee(id,{[field]:value})?"Updated":"Not found");
   }else if(op==="5"){
    const id=Number(await rl.question("Id: "));
    console.log(await crud.deleteEmployee(id)?"Deleted":"Not found");
   }else if(op!=="0") console.log("Invalid option");
  }
 }finally{rl.close();await crud.close();}
}
main().catch(e=>{console.error(e);process.exitCode=1;});
