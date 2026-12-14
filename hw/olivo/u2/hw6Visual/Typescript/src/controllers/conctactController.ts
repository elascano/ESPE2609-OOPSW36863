import type { Request, Response } from "express";
import { randomUUID } from "crypto";
import { Contact } from "../models/Contact.js";

const VALID_TYPES = ["Family", "Friend", "Work", "Other"] as const;
const VALID_GENDERS = ["Male", "Female", "Other"] as const;

type ContactType = (typeof VALID_TYPES)[number];
type ContactGender = (typeof VALID_GENDERS)[number];

function normalizeType(value: unknown): ContactType {
  return typeof value === "string" && (VALID_TYPES as readonly string[]).includes(value)
    ? (value as ContactType)
    : "Family";
}

function normalizeGender(value: unknown): ContactGender {
  return typeof value === "string" && (VALID_GENDERS as readonly string[]).includes(value)
    ? (value as ContactGender)
    : "Male";
}

function normalizeHobbies(value: unknown): string[] {
  if (!Array.isArray(value)) {
    return [];
  }
  return value.filter((item): item is string => typeof item === "string");
}

function readIdParam(req: Request): string | null {
  const rawId = req.params.id;
  if (typeof rawId !== "string") {
    return null;
  }
  const trimmed = rawId.trim();
  return trimmed.length > 0 ? trimmed : null;
}

export const addContact = async (req: Request, res: Response): Promise<void> => {
  try {
    const body = (req.body ?? {}) as Record<string, unknown>;
    const firstname = typeof body.firstname === "string" ? body.firstname.trim() : "";
    const lastname = typeof body.lastname === "string" ? body.lastname.trim() : "";

    if (!firstname || !lastname) {
      res.status(400).json({ message: "First Name and Last Name are required." });
      return;
    }

    const newContact = new Contact({
      id: randomUUID(),
      firstname,
      lastname,
      isknown: Boolean(body.isknown),
      email: typeof body.email === "string" ? body.email.trim() : "",
      phone: typeof body.phone === "string" ? body.phone.trim() : "",
      type: normalizeType(body.type),
      gender: normalizeGender(body.gender),
      hobbies: normalizeHobbies(body.hobbies),
      birthday: typeof body.birthday === "string" ? body.birthday : "",
      comments: typeof body.comments === "string" ? body.comments.trim() : "",
    });

    const saved = await newContact.save();
    res.status(201).json(saved);
  } catch (error) {
    res.status(500).json({ message: "Error adding contact", error: String(error) });
  }
};

export const getContacts = async (req: Request, res: Response): Promise<void> => {
  try {
    const fn = typeof req.query.firstname === "string" ? req.query.firstname.trim().toLowerCase() : "";
    const ln = typeof req.query.lastname === "string" ? req.query.lastname.trim().toLowerCase() : "";

    const contacts = await Contact.find().sort({ createdAt: -1 });
    const filtered = contacts.filter((c) => {
      const matchFn = !fn || c.firstname.toLowerCase().includes(fn);
      const matchLn = !ln || c.lastname.toLowerCase().includes(ln);
      return matchFn && matchLn;
    });

    res.json(filtered);
  } catch (error) {
    res.status(500).json({ message: "Error fetching contacts", error: String(error) });
  }
};

export const updateContact = async (req: Request, res: Response): Promise<void> => {
  try {
    const id = readIdParam(req);
    if (!id) {
      res.status(400).json({ message: "Valid Contact ID is required." });
      return;
    }

    const body = (req.body ?? {}) as Record<string, unknown>;
    const firstname = typeof body.firstname === "string" ? body.firstname.trim() : "";
    const lastname = typeof body.lastname === "string" ? body.lastname.trim() : "";

    if (!firstname || !lastname) {
      res.status(400).json({ message: "First Name and Last Name are required." });
      return;
    }

    const updated = await Contact.findOneAndUpdate(
      { id },
      {
        $set: {
          firstname,
          lastname,
          isknown: Boolean(body.isknown),
          email: typeof body.email === "string" ? body.email.trim() : "",
          phone: typeof body.phone === "string" ? body.phone.trim() : "",
          type: normalizeType(body.type),
          gender: normalizeGender(body.gender),
          hobbies: normalizeHobbies(body.hobbies),
          birthday: typeof body.birthday === "string" ? body.birthday : "",
          comments: typeof body.comments === "string" ? body.comments.trim() : "",
        },
      },
      { new: true }
    );

    if (!updated) {
      res.status(404).json({ message: "Contact not found." });
      return;
    }

    res.json(updated);
  } catch (error) {
    res.status(500).json({ message: "Error updating contact", error: String(error) });
  }
};

export const deleteContact = async (req: Request, res: Response): Promise<void> => {
  try {
    const id = readIdParam(req);
    if (!id) {
      res.status(400).json({ message: "Valid Contact ID is required." });
      return;
    }

    const deleted = await Contact.findOneAndDelete({ id });

    if (!deleted) {
      res.status(404).json({ message: "Contact not found." });
      return;
    }

    res.json({ message: "Contact deleted successfully." });
  } catch (error) {
    res.status(500).json({ message: "Error deleting contact", error: String(error) });
  }
};