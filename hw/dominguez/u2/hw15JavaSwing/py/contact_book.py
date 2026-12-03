"""ContactBook - versión en Python (tkinter).

Equivale al proyecto Java Swing:
Splash -> Login -> Menú -> Formulario de contactos (con validaciones).

Ejecutar:  python contact_book.py
"""

import re
import tkinter as tk
from datetime import datetime
from tkinter import messagebox, ttk


# ---------------------------------------------------------------- Modelo
class Contact:
    def __init__(self, contact_id, first_name, last_name, email, is_known,
                 cell_phone_number, contact_type, gender, hobbies,
                 instagram, birth_date):
        self.id = contact_id
        self.first_name = first_name
        self.last_name = last_name
        self.email = email
        self.is_known = is_known
        self.cell_phone_number = cell_phone_number
        self.type = contact_type      # Friend / Family member / Job mate / Team mate
        self.gender = gender          # 'M' o 'F'
        self.hobbies = hobbies        # lista de str
        self.instagram = instagram
        self.birth_date = birth_date  # datetime

    def __str__(self):
        # Igual que toString() en Java: la fecha va como dd/MM/yyyy, sin hora
        return (f"id={self.id}, firstName={self.first_name}, lastName={self.last_name}\n"
                f", email={self.email}, isKnown={str(self.is_known).lower()}\n"
                f", cellPhoneNumber={self.cell_phone_number}, type={self.type}\n"
                f", gender={self.gender}, hobbies=[{', '.join(self.hobbies)}]\n"
                f", instagram={self.instagram}, "
                f"birthDate={self.birth_date.strftime('%d/%m/%Y')}}}")


# ----------------------------------------------------------- Validaciones
NAME_PATTERN = r"[A-Za-zÁÉÍÓÚáéíóúÑñ ]+"
EMAIL_PATTERN = r"[\w.+-]+@[\w-]+(\.[\w-]+)+"


# ---------------------------------------------------------------- Pantallas
class SplashFrame(ttk.Frame):
    def __init__(self, app, from_menu=False):
        super().__init__(app, padding=30)
        self.app = app
        self.from_menu = from_menu

        ttk.Label(self, text="Mateo’s contact book",
                  font=("Segoe UI", 18, "bold")).pack(pady=(0, 6))
        ttk.Label(self, text="0.9.1").pack()
        ttk.Label(self, text="(c)2026").pack()
        ttk.Label(self, text="The OOP designers").pack(pady=(0, 18))
        ttk.Button(self, text="Continue", command=self.next).pack()

    def next(self):
        # Mismo "flag" que fromMenu en Java: desde el menú vuelve al menú,
        # en el primer arranque va al login.
        if self.from_menu:
            self.app.show_menu()
        else:
            self.app.show_login()


class LoginFrame(ttk.Frame):
    USER = "Mateo"
    PASSWORD = "Dominguez"

    def __init__(self, app):
        super().__init__(app, padding=25)
        self.app = app

        ttk.Label(self, text="Credentials",
                  font=("Segoe UI", 14, "bold")).grid(row=0, column=0, columnspan=2, pady=(0, 12))

        ttk.Label(self, text="User Name:").grid(row=1, column=0, sticky="e", pady=4)
        self.user_entry = ttk.Entry(self, width=24)
        self.user_entry.grid(row=1, column=1, pady=4)

        ttk.Label(self, text="Password:").grid(row=2, column=0, sticky="e", pady=4)
        self.password_entry = ttk.Entry(self, width=24, show="*")
        self.password_entry.grid(row=2, column=1, pady=4)

        ttk.Label(self, text="Type:").grid(row=3, column=0, sticky="e", pady=4)
        self.type_combo = ttk.Combobox(self, values=["Admin", "Customer"],
                                       state="readonly", width=21)
        self.type_combo.current(0)
        self.type_combo.grid(row=3, column=1, pady=4)

        buttons = ttk.Frame(self)
        buttons.grid(row=4, column=0, columnspan=2, pady=(14, 0))
        ttk.Button(buttons, text="Login", command=self.login).pack(side="left", padx=5)
        ttk.Button(buttons, text="Cancel", command=app.destroy).pack(side="left", padx=5)

        self.user_entry.focus_set()
        # Enter en cualquiera de los dos campos equivale a pulsar Login
        self.user_entry.bind("<Return>", lambda event: self.login())
        self.password_entry.bind("<Return>", lambda event: self.login())

    def login(self):
        if (self.user_entry.get() == self.USER
                and self.password_entry.get() == self.PASSWORD):
            self.app.show_menu()
        else:
            messagebox.showinfo("Message", "Wrong user name or password")


class MenuFrame(ttk.Frame):
    """Pantalla principal. Las opciones están en la barra de menú."""

    def __init__(self, app):
        super().__init__(app, padding=40)
        ttk.Label(self, text="Contacts Book",
                  font=("Segoe UI", 18, "bold")).pack(pady=(0, 8))
        ttk.Label(self, text="Use the Contacts menu to add a contact.").pack()


class ContactFormFrame(ttk.Frame):
    TYPES = ["Friend", "Family member", "Job mate", "Team mate"]
    HOBBIES = ["Play soccer", "Play guitar", "Watch TV", "Video Games",
               "Listen to music", "Reading", "Cook"]

    def __init__(self, app):
        super().__init__(app, padding=20)
        self.app = app

        ttk.Label(self, text="ADD CONTACTS",
                  font=("Segoe UI", 14, "bold")).grid(row=0, column=0, columnspan=2, pady=(0, 10))

        self.id_entry = self._entry("Id:", 1)
        self.first_name_entry = self._entry("First Name:", 2)
        self.last_name_entry = self._entry("Last Name:", 3)
        self.email_entry = self._entry("Email:", 4)

        ttk.Label(self, text="Known:").grid(row=5, column=0, sticky="e", pady=3)
        self.known_var = tk.BooleanVar()
        ttk.Checkbutton(self, text="Yes", variable=self.known_var).grid(row=5, column=1, sticky="w")

        self.cellphone_entry = self._entry("Cellphone:", 6)

        ttk.Label(self, text="Type:").grid(row=7, column=0, sticky="e", pady=3)
        self.type_combo = ttk.Combobox(self, values=self.TYPES, state="readonly", width=22)
        self.type_combo.current(0)
        self.type_combo.grid(row=7, column=1, sticky="w")

        ttk.Label(self, text="Gender:").grid(row=8, column=0, sticky="e", pady=3)
        self.gender_combo = ttk.Combobox(self, values=["M", "F"], state="readonly", width=22)
        self.gender_combo.current(0)
        self.gender_combo.grid(row=8, column=1, sticky="w")

        ttk.Label(self, text="Hobbies:").grid(row=9, column=0, sticky="ne", pady=3)
        self.hobbies_list = tk.Listbox(self, selectmode=tk.MULTIPLE, height=7,
                                       exportselection=False, width=24)
        for hobby in self.HOBBIES:
            self.hobbies_list.insert(tk.END, hobby)
        self.hobbies_list.grid(row=9, column=1, sticky="w")

        self.instagram_entry = self._entry("Instagram:", 10)
        self.birth_entry = self._entry("Birth Date:", 11)
        ttk.Label(self, text="dd/MM/yyyy", foreground="gray").grid(row=11, column=2, sticky="w", padx=6)

        ttk.Label(self, text="Comments:").grid(row=12, column=0, sticky="ne", pady=3)
        self.comments = tk.Text(self, width=26, height=4)
        self.comments.grid(row=12, column=1, sticky="w")

        buttons = ttk.Frame(self)
        buttons.grid(row=13, column=0, columnspan=3, pady=(14, 0))
        ttk.Button(buttons, text="Save", command=self.save).pack(side="left", padx=5)
        ttk.Button(buttons, text="Cancel", command=self.clear).pack(side="left", padx=5)
        ttk.Button(buttons, text="Return", command=app.show_menu).pack(side="left", padx=5)

    def _entry(self, label, row):
        ttk.Label(self, text=label).grid(row=row, column=0, sticky="e", pady=3)
        entry = ttk.Entry(self, width=25)
        entry.grid(row=row, column=1, sticky="w")
        return entry

    def error(self, message, widget):
        messagebox.showinfo("Message", message)
        widget.focus_set()

    def save(self):
        id_text = self.id_entry.get().strip()
        first_name = self.first_name_entry.get().strip()
        last_name = self.last_name_entry.get().strip()
        email = self.email_entry.get().strip()
        cellphone = self.cellphone_entry.get().strip()
        instagram = self.instagram_entry.get().strip()
        birth_text = self.birth_entry.get().strip()

        # ---- Validaciones (igual que en la versión Java) ----
        if not re.fullmatch(r"[0-9]+", id_text):
            return self.error("El ID debe contener solo números.", self.id_entry)
        if not re.fullmatch(NAME_PATTERN, first_name):
            return self.error("El nombre solo debe tener letras.", self.first_name_entry)
        if not re.fullmatch(NAME_PATTERN, last_name):
            return self.error("El apellido solo debe tener letras.", self.last_name_entry)
        if not re.fullmatch(EMAIL_PATTERN, email):
            return self.error("El correo no es válido (ejemplo: nombre@correo.com).", self.email_entry)
        if not re.fullmatch(r"[0-9]{10}", cellphone):
            return self.error("El celular debe tener 10 dígitos numéricos.", self.cellphone_entry)

        # ---- Fecha de nacimiento dd/MM/yyyy (estricta: rechaza 32/13/2000) ----
        try:
            if not re.fullmatch(r"[0-9]{2}/[0-9]{2}/[0-9]{4}", birth_text):
                raise ValueError
            birth_date = datetime.strptime(birth_text, "%d/%m/%Y")
        except ValueError:
            return self.error("La fecha debe tener el formato dd/MM/yyyy (ejemplo: 25/03/2002).",
                              self.birth_entry)

        hobbies = [self.hobbies_list.get(i) for i in self.hobbies_list.curselection()]

        contact = Contact(int(id_text), first_name, last_name, email,
                          self.known_var.get(), cellphone, self.type_combo.get(),
                          self.gender_combo.get(), hobbies, instagram, birth_date)

        messagebox.showinfo("Contact", str(contact))

    def clear(self):
        for entry in (self.id_entry, self.first_name_entry, self.last_name_entry,
                      self.email_entry, self.cellphone_entry, self.instagram_entry,
                      self.birth_entry):
            entry.delete(0, tk.END)
        self.known_var.set(False)
        self.hobbies_list.selection_clear(0, tk.END)
        self.comments.delete("1.0", tk.END)


# ---------------------------------------------------------------- Aplicación
class App(tk.Tk):
    def __init__(self):
        super().__init__()
        self.title("Mateo’s contact book")
        self.resizable(False, False)
        self.empty_menu = tk.Menu(self)       # sin menú en splash/login/formulario
        self.menu_bar = self._build_menu()    # menú de la pantalla principal
        self.current = None
        self.show_splash()

    def _build_menu(self):
        bar = tk.Menu(self)

        book = tk.Menu(bar, tearoff=0)
        book.add_command(label="About", command=lambda: self.show_splash(from_menu=True))
        book.add_command(label="Exit", command=self.destroy)
        bar.add_cascade(label="Contacts Book", menu=book)

        contacts = tk.Menu(bar, tearoff=0)
        contacts.add_command(label="Add", command=self.show_form)
        contacts.add_command(label="Find", state="disabled")   # pendiente, como en Java
        bar.add_cascade(label="Contacts", menu=contacts)
        return bar

    def _switch(self, frame, with_menu=False):
        # Equivale a dispose() + abrir la siguiente ventana
        if self.current is not None:
            self.current.destroy()
        self.config(menu=self.menu_bar if with_menu else self.empty_menu)
        self.current = frame
        self.current.pack()

    def show_splash(self, from_menu=False):
        self._switch(SplashFrame(self, from_menu))

    def show_login(self):
        self._switch(LoginFrame(self))

    def show_menu(self):
        self._switch(MenuFrame(self), with_menu=True)

    def show_form(self):
        self._switch(ContactFormFrame(self))


if __name__ == "__main__":
    App().mainloop()
