from typing import List, Optional
from model.contact import Contact


class ContactController:
    def __init__(self):
        self.contacts: List[Contact] = [
            Contact(1, "Danilo", "Simba", 18, "Family", "Male", ["Programming", "Gaming"], "ESPE Student")
        ]

    def add_contact(self, contact: Contact) -> bool:
        if any(c.id == contact.id for c in self.contacts):
            return False
        self.contacts.append(contact)
        return True

    def get_all(self) -> List[Contact]:
        return self.contacts

    def find_by_id(self, contact_id: int) -> Optional[Contact]:
        for c in self.contacts:
            if c.id == contact_id:
                return c
        return None

    def delete_contact(self, contact_id: int) -> bool:
        contact = self.find_by_id(contact_id)
        if contact:
            self.contacts.remove(contact)
            return True
        return False