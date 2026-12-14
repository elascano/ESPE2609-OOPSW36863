import express from "express";
import mongoose from "mongoose";
import path from "path";
import { fileURLToPath } from "url";
import contactRoutes from "./contactRoutes.js";

const __filename = fileURLToPath(import.meta.url);
const __dirname = path.dirname(__filename);

const app = express();
const PORT = 3000;
const MONGO_URI = "mongodb+srv://hjose303:Nestor19Jose@cluster0.xnckdig.mongodb.net/Contacts?retryWrites=true&w=majority";

app.use(express.json());
app.use(express.static(path.join(__dirname, "../../public")));
app.use("/api/contacts", contactRoutes);

mongoose
  .connect(MONGO_URI)
  .then(() => {
    console.log("Connected to MongoDB");
    app.listen(PORT, () => {
      console.log(`Server running on http://localhost:${PORT}`);
    });
  })
  .catch((err) => {
    console.error("MongoDB connection error:", err);
  });