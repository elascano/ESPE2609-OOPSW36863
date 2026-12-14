import mongoose, { Schema, Document } from "mongoose";

export interface IContact extends Document {
  id: string;
  firstname: string;
  lastname: string;
  isknown: boolean;
  email: string;
  phone: string;
  type: "Family" | "Friend" | "Work" | "Other";
  gender: "Male" | "Female" | "Other";
  hobbies: string[];
  birthday: string;
  comments: string;
}

const ContactSchema = new Schema<IContact>(
  {
    id: { type: String, required: true, unique: true },
    firstname: { type: String, required: true, trim: true },
    lastname: { type: String, required: true, trim: true },
    isknown: { type: Boolean, default: false },
    email: { type: String, default: "", trim: true },
    phone: { type: String, default: "", trim: true },
    type: {
      type: String,
      enum: ["Family", "Friend", "Work", "Other"],
      default: "Family",
    },
    gender: {
      type: String,
      enum: ["Male", "Female", "Other"],
      default: "Male",
    },
    hobbies: { type: [String], default: [] },
    birthday: { type: String, default: "" },
    comments: { type: String, default: "" },
  },
  { timestamps: true }
);

export const Contact = mongoose.model<IContact>("Contact", ContactSchema, "contacts");