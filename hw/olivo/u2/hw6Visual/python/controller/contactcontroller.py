import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parent.parent))

from model.contact import Contact
from model.database import Database

class ContactController:
    def __init__(self, db_uri, db_name):
        self.database = Database(db_uri, db_name)
        self.database.connect()
        
    #Crud operations    
    def add_contact(self, firstname, lastname, isknown, email, phone, type, gender, hobbies, 
                 birthday, comments):
        contact = Contact(firstname, lastname, isknown, email, phone, type, gender, hobbies,
                 birthday, comments)
        contact_data = {
            "id": contact.get_id(),
            "firstname": contact.get_firstname(),
            "lastname": contact.get_lastname(),
            "email": contact.get_email(),
            "phone": contact.get_phone(),
            "isknown": contact.get_isknown(),
            "gender": contact.get_gender(),
            "hobbies": contact.get_hobbies(),
            "birthday": contact.get_birthday(),
            "type": contact.get_type(),
            "comments": contact.get_comments()
        }
        result = self.database.db.contacts.insert_one(contact_data)
        return result
    
    def get_all_contacts(self):
        contacts = self.database.db.contacts.find()
        return list(contacts)
    
    def get_contact_by_id(self, contact_id):
        contact = self.database.db.contacts.find_one({"id": contact_id})
        return contact
    
    def getcontactbyfirstname(self, firstname):
        contact = self.database.db.contacts.find_one({"firstname": firstname})
        return contact
    
    def getcontactbylastname(self, lastname):
        contact = self.database.db.contacts.find_one({"lastname": lastname})
        return contact
    
    def update_contact(self, contact_id, updated_data):
        result = self.database.db.contacts.update_one({"id": contact_id}, {"$set": updated_data})
        return result.modified_count
    
    def delete_contact(self, contact_id):
        result = self.database.db.contacts.delete_one({"id": contact_id})
        return result.deleted_count
    
    