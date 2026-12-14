import tkinter as tk
from controller.contact_controller import ContactController
from view.splash import ContactsBookSplash
from view.frm_login import FrmLogin
from view.frm_contacts_book import FrmContactsBook


def main():
    root = tk.Tk()
    root.withdraw()  

    controller = ContactController()

    def open_main_menu():
        FrmContactsBook(root, controller)

    def open_login():
        FrmLogin(root, on_login_success=open_main_menu)

    ContactsBookSplash(root, on_finish=open_login)
    root.mainloop()


if __name__ == "__main__":
    main()