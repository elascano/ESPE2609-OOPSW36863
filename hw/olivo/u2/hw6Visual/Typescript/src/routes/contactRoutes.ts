// src/routes/contactRoutes.ts
import { Router } from "express";
import {
  addContact,
  getContacts,
  updateContact,
  deleteContact,
} from "../controllers/conctactController.js";

const router = Router();

router.get("/", getContacts);
router.post("/", addContact);
router.put("/:id", updateContact);
router.delete("/:id", deleteContact);

export default router;