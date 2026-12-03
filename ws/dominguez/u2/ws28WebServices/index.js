//Mateo's port 3006
const port = 3006
const express = require("express");
const app = express();
const mongoose = require("mongoose");

mongoose.connect(`mongodb+srv://msdominguez1_db_user:Mateo2764@cluster0.xoxdfsg.mongodb.net/OOPStore?retryWrites=true&w=majority&appName=Cluster0`);

const db = mongoose.connection;
db.on("error", (error) => console.error(error));
db.once("open",()=> console.log("System connected to Mateo's Database"));
app.use(express.json());
const customerRouter = require("./routes/customerRoutes");
app.use("/OOPStore", customerRouter);
app.listen(port, ()=> console.log ( "Mateo's Computers Store Server is running on port --> " + port));