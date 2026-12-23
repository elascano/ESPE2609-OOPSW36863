// @author Lesly Muzo
const express=require("express");
const Customer=require("../models/customer");
const router=express.Router();

router.get("/customers",async(req,res)=>{
 try{res.json(await Customer.find());}
 catch(e){res.status(500).json({message:e.message});}
});
router.get("/customers/:id",async(req,res)=>{
 try{
  const id=Number(req.params.id);if(!Number.isInteger(id))return res.status(400).json({message:"Id must be an integer"});
  const item=await Customer.findOne({id});if(!item)return res.status(404).json({message:"Customer not found"});
  res.json(item);
 }catch(e){res.status(500).json({message:e.message});}
});
router.post("/customers",async(req,res)=>{
 try{
  const item=await Customer.create(req.body);res.status(201).json(item);
 }catch(e){res.status(400).json({message:e.message});}
});
router.put("/customers/:id",async(req,res)=>{
 try{
  const id=Number(req.params.id);if(!Number.isInteger(id))return res.status(400).json({message:"Id must be an integer"});
  const allowed=["name","age","moneySpent"],changes={};
  for(const key of allowed)if(req.body[key]!==undefined)changes[key]=req.body[key];
  if(!Object.keys(changes).length)return res.status(400).json({message:"Send at least one field to update"});
  const item=await Customer.findOneAndUpdate({id},{$set:changes},{new:true,runValidators:true});
  if(!item)return res.status(404).json({message:"Customer not found"});
  res.json(item);
 }catch(e){res.status(400).json({message:e.message});}
});
router.delete("/customers/:id",async(req,res)=>{
 try{
  const id=Number(req.params.id);if(!Number.isInteger(id))return res.status(400).json({message:"Id must be an integer"});
  const item=await Customer.findOneAndDelete({id});if(!item)return res.status(404).json({message:"Customer not found"});
  res.json({message:"Customer deleted",customer:item});
 }catch(e){res.status(500).json({message:e.message});}
});
module.exports=router;
