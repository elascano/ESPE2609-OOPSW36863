class Contact:
    __id = 0
    def __init__(self, firstname, lastname, isknown, email, phone, type, gender, hobbies, 
                 birthday, comments):
        self.__id = Contact.__id
        Contact.__id += 1
        self.__firstname = firstname
        self.__lastname = lastname
        self.__email = email
        self.__phone = phone
        self.__isknown = isknown
        self.__gender = gender
        self.__hobbies = hobbies
        self.__birthday = birthday
        self.__type = type
        self.__comments = comments
    
    
        
    def __str__(self):
        return f"Contact(firstname={self.__firstname}, lastname={self.__lastname}, email={self.__email}, phone={self.__phone}, isknown={self.__isknown}, gender={self.__gender}, hobbies={self.__hobbies}, birthday={self.__birthday}, type={self.__type}, comments={self.__comments})"    
        
    # Getters and Setters
    def get_id(self):
        return self.__id
    def get_firstname(self):
        return self.__firstname
    def get_lastname(self):
        return self.__lastname
    def get_email(self):
        return self.__email
    def get_phone(self):
        return self.__phone
    def get_isknown(self):
        return self.__isknown
    def get_gender(self):
        return self.__gender
    def get_hobbies(self):
        return self.__hobbies
    def get_birthday(self):
        return self.__birthday
    def get_type(self):
        return self.__type
    def get_comments(self):
        return self.__comments
    def set_id(self, id):
        self.__id = id
    def set_firstname(self, firstname):
        self.__firstname = firstname
    def set_lastname(self, lastname):
        self.__lastname = lastname
    def set_email(self, email):
        self.__email = email
    def set_phone(self, phone):
        self.__phone = phone
    def set_isknown(self, isknown):
        self.__isknown = isknown
    def set_gender(self, gender):   
        self.__gender = gender
    def set_hobbies(self, hobbies):
        self.__hobbies = hobbies
    def set_birthday(self, birthday):
        self.__birthday = birthday
    def set_type(self, type):
        self.__type = type
    def set_comments(self, comments):
        self.__comments = comments