const port = 3019
const express = require ("express");
const app = express();
const mongoose = require("mongoose");

mongoose.connect("mongodb+srv://disimba_db_user:ejYCuhCKC2DZHRzs@cluster0.8w9ejcs.mongodb.net/OOPStore");

const db= mongoose.connection;
db.on("error", (error)=> console.error(error));
db.once("open", ()=> console.log("System connected to MongoDb Database"));
app.use(express.json());
const customerRouter = require("./routes/customerRoutes");
app.use("/computerstore", customerRouter);
app.listen(port, () => console.log(`Danilo's Computers Store Server is running at http://localhost:${port}/computerstore/customers`));