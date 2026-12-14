import tkinter as tk
from view.frm_contacts import FrmContacts


class FrmContactsBook(tk.Toplevel):
    def __init__(self, parent, controller):
        super().__init__(parent)
        self.controller = controller
        self.title("Danilo's Contacts Book - Main Menu")
        self.geometry("600x400")
        self._center_window(600, 400)
        self.protocol("WM_DELETE_WINDOW", parent.destroy)

        menubar = tk.Menu(self)

        contacts_menu = tk.Menu(menubar, tearoff=0)
        contacts_menu.add_command(label="Manage Contacts", command=self._open_contacts)
        menubar.add_cascade(label="Contacts", menu=contacts_menu)

        system_menu = tk.Menu(menubar, tearoff=0)
        system_menu.add_command(label="Exit", command=parent.destroy)
        menubar.add_cascade(label="System", menu=system_menu)

        self.config(menu=menubar)

        tk.Label(
            self, text="Welcome to Contacts Book", font=("Segoe UI", 18, "bold")
        ).pack(pady=(90, 10))

        tk.Button(
            self, text="Open Contacts Manager", width=22, height=2,
            bg="#0284c7", fg="white", font=("Segoe UI", 10, "bold"),
            command=self._open_contacts
        ).pack(pady=15)

    def _center_window(self, w, h):
        x = (self.winfo_screenwidth() // 2) - (w // 2)
        y = (self.winfo_screenheight() // 2) - (h // 2)
        self.geometry(f"{w}x{h}+{x}+{y}")

    def _open_contacts(self):
        FrmContacts(self, self.controller)