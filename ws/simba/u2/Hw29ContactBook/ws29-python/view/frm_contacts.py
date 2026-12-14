import tkinter as tk
from tkinter import ttk, messagebox
from model.contact import Contact


class FrmContacts(tk.Toplevel):
    def __init__(self, parent, controller):
        super().__init__(parent)
        self.controller = controller
        self.title("CONTACTS")
        self.geometry("900x540")
        self._center_window(900, 540)

        tk.Label(self, text="CONTACTS", font=("Segoe UI", 16, "bold")).pack(pady=10)

    
        form_frame = tk.Frame(self)
        form_frame.pack(padx=15, pady=5, fill="x")

        tk.Label(form_frame, text="Id:").grid(row=0, column=0, sticky="e", padx=5, pady=4)
        self.txt_id = tk.Entry(form_frame, width=20)
        self.txt_id.grid(row=0, column=1, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="First Name:").grid(row=1, column=0, sticky="e", padx=5, pady=4)
        self.txt_first_name = tk.Entry(form_frame, width=25)
        self.txt_first_name.grid(row=1, column=1, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="Last Name:").grid(row=2, column=0, sticky="e", padx=5, pady=4)
        self.txt_last_name = tk.Entry(form_frame, width=25)
        self.txt_last_name.grid(row=2, column=1, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="Age:").grid(row=3, column=0, sticky="e", padx=5, pady=4)
        self.txt_age = tk.Entry(form_frame, width=10)
        self.txt_age.grid(row=3, column=1, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="Type:").grid(row=4, column=0, sticky="e", padx=5, pady=4)
        self.cmb_type = ttk.Combobox(form_frame, values=["Family", "Friend", "Job", "Unknown"], state="readonly", width=22)
        self.cmb_type.current(0)
        self.cmb_type.grid(row=4, column=1, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="Sex:").grid(row=5, column=0, sticky="e", padx=5, pady=4)
        self.sex_var = tk.StringVar(value="Male")
        sex_frame = tk.Frame(form_frame)
        sex_frame.grid(row=5, column=1, sticky="w", padx=5)
        tk.Radiobutton(sex_frame, text="Male", variable=self.sex_var, value="Male").pack(side="left")
        tk.Radiobutton(sex_frame, text="Female", variable=self.sex_var, value="Female").pack(side="left")

        
        tk.Label(form_frame, text="Hobbies:").grid(row=0, column=2, sticky="ne", padx=(30, 5), pady=4)
        self.lst_hobbies = tk.Listbox(form_frame, selectmode="multiple", height=4, width=22, exportselection=False)
        for hobby in ["Programming", "Gaming", "Soccer", "Music", "Reading"]:
            self.lst_hobbies.insert(tk.END, hobby)
        self.lst_hobbies.grid(row=0, column=3, rowspan=2, sticky="w", padx=5, pady=4)

        tk.Label(form_frame, text="Comments:").grid(row=2, column=2, sticky="ne", padx=(30, 5), pady=4)
        self.txt_comments = tk.Text(form_frame, height=4, width=28)
        self.txt_comments.grid(row=2, column=3, rowspan=3, sticky="w", padx=5, pady=4)

        # Botones CRUD
        btn_frame = tk.Frame(self)
        btn_frame.pack(pady=10)

        tk.Button(btn_frame, text="Save", width=12, bg="#16a34a", fg="white", command=self._save_contact).pack(side="left", padx=8)
        tk.Button(btn_frame, text="Find by Id", width=12, bg="#0284c7", fg="white", command=self._find_contact).pack(side="left", padx=8)
        tk.Button(btn_frame, text="Delete", width=12, bg="#dc2626", fg="white", command=self._delete_contact).pack(side="left", padx=8)
        tk.Button(btn_frame, text="Clear", width=12, command=self._clear_fields).pack(side="left", padx=8)
        tk.Button(btn_frame, text="Back to Menu", width=14, bg="#475569", fg="white", command=self.destroy).pack(side="left", padx=8)
      
        columns = ("id", "first_name", "last_name", "age", "type", "sex", "hobbies", "comments")
        self.tree = ttk.Treeview(self, columns=columns, show="headings", height=8)
        for col in columns:
            self.tree.heading(col, text=col.replace("_", " ").title())
            self.tree.column(col, width=95)
        self.tree.pack(padx=15, pady=10, fill="both", expand=True)

        self._refresh_table()

    def _center_window(self, w, h):
        x = (self.winfo_screenwidth() // 2) - (w // 2)
        y = (self.winfo_screenheight() // 2) - (h // 2)
        self.geometry(f"{w}x{h}+{x}+{y}")

    def _refresh_table(self):
        for row in self.tree.get_children():
            self.tree.delete(row)
        for c in self.controller.get_all():
            self.tree.insert("", tk.END, values=(
                c.id, c.first_name, c.last_name, c.age,
                c.contact_type, c.sex, ", ".join(c.hobbies), c.comments
            ))

    def _save_contact(self):
        try:
            contact_id = int(self.txt_id.get().strip())
            age = int(self.txt_age.get().strip())
        except ValueError:
            messagebox.showwarning("Validation", "Id and Age must be numbers.")
            return

        first_name = self.txt_first_name.get().strip()
        last_name = self.txt_last_name.get().strip()
        if not first_name or not last_name:
            messagebox.showwarning("Validation", "First Name and Last Name are required.")
            return

        selected_hobbies = [self.lst_hobbies.get(i) for i in self.lst_hobbies.curselection()]
        comments = self.txt_comments.get("1.0", tk.END).strip()

        new_contact = Contact(
            id=contact_id,
            first_name=first_name,
            last_name=last_name,
            age=age,
            contact_type=self.cmb_type.get(),
            sex=self.sex_var.get(),
            hobbies=selected_hobbies,
            comments=comments
        )

        if self.controller.add_contact(new_contact):
            messagebox.showinfo("Success", "Contact saved successfully!")
            self._refresh_table()
            self._clear_fields()
        else:
            messagebox.showerror("Error", f"Contact with ID {contact_id} already exists.")

    def _find_contact(self):
        try:
            contact_id = int(self.txt_id.get().strip())
        except ValueError:
            messagebox.showwarning("Validation", "Enter a valid numeric ID to search.")
            return

        contact = self.controller.find_by_id(contact_id)
        if contact:
            self._clear_fields()
            self.txt_id.insert(0, str(contact.id))
            self.txt_first_name.insert(0, contact.first_name)
            self.txt_last_name.insert(0, contact.last_name)
            self.txt_age.insert(0, str(contact.age))
            self.cmb_type.set(contact.contact_type)
            self.sex_var.set(contact.sex)
            self.txt_comments.insert("1.0", contact.comments)
        else:
            messagebox.showinfo("Not Found", f"No contact found with ID {contact_id}")

    def _delete_contact(self):
        try:
            contact_id = int(self.txt_id.get().strip())
        except ValueError:
            messagebox.showwarning("Validation", "Enter a valid numeric ID to delete.")
            return

        if self.controller.delete_contact(contact_id):
            messagebox.showinfo("Deleted", "Contact deleted.")
            self._refresh_table()
            self._clear_fields()
        else:
            messagebox.showerror("Error", "Contact ID not found.")

    def _clear_fields(self):
        self.txt_id.delete(0, tk.END)
        self.txt_first_name.delete(0, tk.END)
        self.txt_last_name.delete(0, tk.END)
        self.txt_age.delete(0, tk.END)
        self.cmb_type.current(0)
        self.sex_var.set("Male")
        self.lst_hobbies.selection_clear(0, tk.END)
        self.txt_comments.delete("1.0", tk.END)