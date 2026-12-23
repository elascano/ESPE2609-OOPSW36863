// @author Lesly Muzo
require("dotenv").config();
const express=require("express");
const mongoose=require("mongoose");
const customerRouter=require("./routes/customerRouter");
const app=express();
const PORT=process.env.PORT || 3013;
if(!process.env.MONGODB_URI) throw new Error("Set MONGODB_URI in environment");
mongoose.connect(process.env.MONGODB_URI)
 .then(()=>console.log("Connected to MongoDB"))
 .catch(error=>console.error("MongoDB connection error:",error));
app.use(express.json());
app.use("/computerstore",customerRouter);
app.listen(PORT,()=>console.log(`Customer API running on port ${PORT}`));
