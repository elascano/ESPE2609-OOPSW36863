import type { Contact } from "../model/Contact";

export class ContactController {
  private contacts: Contact[] = [
    {
      id: 1,
      firstName: "Danilo",
      lastName: "Simba",
      age: 18,
      contactType: "Family",
      sex: "Male",
      hobbies: ["Programming", "Gaming"],
      comments: "ESPE Student",
    },
  ];

  public addContact(contact: Contact): boolean {
    if (this.contacts.some((c) => c.id === contact.id)) {
      return false;
    }
    this.contacts.push(contact);
    return true;
  }

  public getAll(): Contact[] {
    return this.contacts;
  }

  public findById(id: number): Contact | undefined {
    return this.contacts.find((c) => c.id === id);
  }

  public deleteContact(id: number): boolean {
    const index = this.contacts.findIndex((c) => c.id === id);
    if (index !== -1) {
      this.contacts.splice(index, 1);
      return true;
    }
    return false;
  }
}