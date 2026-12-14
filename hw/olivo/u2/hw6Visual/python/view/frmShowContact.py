import tkinter as tk
from tkinter import messagebox, ttk
from tkcalendar import DateEntry
from datetime import date, datetime
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))
from controller.contactcontroller import ContactController

uri = "mongodb+srv://hjose303:Nestor19Jose@cluster0.xnckdig.mongodb.net/"
database_name = "Contacts"
controller = ContactController(uri, database_name)

selected_contact_id = None
is_navigating = False


def open_menu():
    global is_navigating
    if is_navigating:
        return
    is_navigating = True
    menu_path = Path(__file__).resolve().parent / "frmMenu.py"
    screen.destroy()
    subprocess.Popen([sys.executable, str(menu_path)])


def on_close():
    open_menu()


def load_table(contacts=None):
    for item in tree.get_children():
        tree.delete(item)

    if contacts is None:
        try:
            contacts = controller.get_all_contacts()
        except Exception as e:
            messagebox.showerror("Error", f"Could not load contacts: {str(e)}")
            return

    for c in contacts:
        hobbies_val = c.get("hobbies", [])
        hobbies_str = ", ".join(hobbies_val) if isinstance(hobbies_val, list) else str(hobbies_val)
        is_known_str = "Yes" if c.get("isknown") else "No"
        contact_id_val = c.get("id", str(c.get("_id", "")))

        tree.insert("", tk.END, values=(
            contact_id_val,
            c.get("firstname", ""),
            c.get("lastname", ""),
            is_known_str,
            c.get("email", ""),
            c.get("phone", ""),
            c.get("type", ""),
            c.get("gender", ""),
            hobbies_str,
            c.get("birthday", ""),
            c.get("comments", "")
        ))


def search_contacts(event=None):
    fn_query = txtSearchFirstName.get().strip().lower()
    ln_query = txtSearchLastName.get().strip().lower()

    try:
        all_contacts = controller.get_all_contacts()
        filtered = [
            c for c in all_contacts
            if fn_query in str(c.get("firstname", "")).lower()
            and ln_query in str(c.get("lastname", "")).lower()
        ]
        load_table(filtered)
    except Exception as e:
        messagebox.showerror("Error", f"Search failed: {str(e)}")


def reset_search():
    txtSearchFirstName.delete(0, tk.END)
    txtSearchLastName.delete(0, tk.END)
    load_table()


def clear_selection():
    global selected_contact_id
    selected_contact_id = None
    txtFirstName.delete(0, tk.END)
    txtLastName.delete(0, tk.END)
    is_known_var.set(False)
    txtEmail.delete(0, tk.END)
    txtPhone.delete(0, tk.END)
    cmbType.current(0)
    cmbGender.current(0)
    lstHobbies.selection_clear(0, tk.END)
    calBirthday.set_date(date.today())
    txtComments.delete("1.0", tk.END)
    for sel in tree.selection():
        tree.selection_remove(sel)


def on_row_select(event):
    global selected_contact_id
    selected = tree.selection()
    if not selected:
        return

    values = tree.item(selected[0], "values")
    if not values:
        return

    selected_contact_id = values[0]

    contact_doc = controller.get_contact_by_id(selected_contact_id)
    if contact_doc:
        txtFirstName.delete(0, tk.END)
        txtFirstName.insert(0, contact_doc.get("firstname", ""))

        txtLastName.delete(0, tk.END)
        txtLastName.insert(0, contact_doc.get("lastname", ""))

        is_known_var.set(bool(contact_doc.get("isknown", False)))

        txtEmail.delete(0, tk.END)
        txtEmail.insert(0, contact_doc.get("email", ""))

        txtPhone.delete(0, tk.END)
        txtPhone.insert(0, contact_doc.get("phone", ""))

        c_type = contact_doc.get("type", "")
        if c_type in cmbType["values"]:
            cmbType.set(c_type)
        else:
            cmbType.current(0)

        c_gender = contact_doc.get("gender", "")
        if c_gender in cmbGender["values"]:
            cmbGender.set(c_gender)
        else:
            cmbGender.current(0)

        lstHobbies.selection_clear(0, tk.END)
        hobbies_data = contact_doc.get("hobbies", [])
        if not isinstance(hobbies_data, list):
            hobbies_data = [h.strip() for h in str(hobbies_data).split(",") if h.strip()]
        for idx in range(lstHobbies.size()):
            if lstHobbies.get(idx) in hobbies_data:
                lstHobbies.selection_set(idx)

        try:
            parsed_date = datetime.strptime(str(contact_doc.get("birthday", "")), "%Y-%m-%d").date()
            calBirthday.set_date(parsed_date)
        except Exception:
            calBirthday.set_date(date.today())

        txtComments.delete("1.0", tk.END)
        txtComments.insert("1.0", contact_doc.get("comments", ""))


def update_contact():
    if not selected_contact_id:
        messagebox.showwarning("Selection Required", "Please select a contact from the table to update.")
        return

    first_name = txtFirstName.get().strip()
    last_name = txtLastName.get().strip()
    if not first_name or not last_name:
        messagebox.showerror("Error", "First Name and Last Name are required.")
        return

    updated_data = {
        "firstname": first_name,
        "lastname": last_name,
        "isknown": is_known_var.get(),
        "email": txtEmail.get().strip(),
        "phone": txtPhone.get().strip(),
        "type": cmbType.get(),
        "gender": cmbGender.get(),
        "hobbies": [lstHobbies.get(i) for i in lstHobbies.curselection()],
        "birthday": str(calBirthday.get_date()),
        "comments": txtComments.get("1.0", "end-1c").strip()
    }

    try:
        modified_count = controller.update_contact(selected_contact_id, updated_data)
        if modified_count > 0:
            messagebox.showinfo("Success", "Contact updated successfully.")
            clear_selection()
            load_table()
        else:
            messagebox.showinfo("Info", "No changes were made to the contact.")
    except Exception as e:
        messagebox.showerror("Error", f"An error occurred: {str(e)}")


def delete_contact():
    if not selected_contact_id:
        messagebox.showwarning("Selection Required", "Please select a contact from the table to delete.")
        return

    confirm = messagebox.askyesno("Confirm Delete", "Are you sure you want to delete this contact?")
    if not confirm:
        return

    try:
        deleted_count = controller.delete_contact(selected_contact_id)
        if deleted_count > 0:
            messagebox.showinfo("Deleted", "Contact deleted successfully.")
            clear_selection()
            load_table()
        else:
            messagebox.showerror("Error", "Failed to delete contact.")
    except Exception as e:
        messagebox.showerror("Error", f"An error occurred: {str(e)}")


screen_width = 1180
screen_height = 760

screen = tk.Tk()
screen.title("Contact Management System - Directory & Actions")
screen.resizable(False, False)
screen.configure(bg="#F3F4F6")
screen.protocol("WM_DELETE_WINDOW", on_close)

x = (screen.winfo_screenwidth() // 2) - (screen_width // 2)
y = (screen.winfo_screenheight() // 2) - (screen_height // 2)
screen.geometry(f"{screen_width}x{screen_height}+{x}+{y}")

style = ttk.Style()
style.theme_use("clam")
style.configure("TCombobox", fieldbackground="#F9FAFB", background="#FFFFFF", padding=4)
style.configure("Treeview", font=("Segoe UI", 9), rowheight=26, background="#FFFFFF", fieldbackground="#FFFFFF")
style.configure("Treeview.Heading", font=("Segoe UI", 9, "bold"), background="#E5E7EB", foreground="#111827")
style.map("Treeview", background=[("selected", "#2563EB")], foreground=[("selected", "#FFFFFF")])

card = tk.Frame(
    screen,
    bg="#FFFFFF",
    padx=28,
    pady=20,
    highlightbackground="#E5E7EB",
    highlightthickness=1
)
card.place(relx=0.5, rely=0.5, anchor="center")

lblTitle = tk.Label(card, text="Contact Directory & Management", font=("Segoe UI", 18, "bold"), bg="#FFFFFF", fg="#111827")
lblTitle.pack(pady=(0, 12))

label_style = {"font": ("Segoe UI", 9, "bold"), "bg": "#FFFFFF", "fg": "#374151"}
entry_style = {
    "font": ("Segoe UI", 9),
    "width": 22,
    "bg": "#F9FAFB",
    "fg": "#111827",
    "relief": "solid",
    "bd": 1,
    "highlightthickness": 1,
    "highlightbackground": "#D1D5DB",
    "highlightcolor": "#2563EB"
}

search_frame = tk.Frame(card, bg="#F9FAFB", padx=15, pady=10, highlightbackground="#E5E7EB", highlightthickness=1)
search_frame.pack(fill="x", pady=(0, 12))

tk.Label(search_frame, text="First Name:", font=("Segoe UI", 9, "bold"), bg="#F9FAFB", fg="#374151").pack(side="left", padx=(0, 6))
txtSearchFirstName = tk.Entry(search_frame, **{**entry_style, "bg": "#FFFFFF", "width": 20})
txtSearchFirstName.pack(side="left", padx=(0, 18), ipady=3)
txtSearchFirstName.bind("<KeyRelease>", search_contacts)

tk.Label(search_frame, text="Last Name:", font=("Segoe UI", 9, "bold"), bg="#F9FAFB", fg="#374151").pack(side="left", padx=(0, 6))
txtSearchLastName = tk.Entry(search_frame, **{**entry_style, "bg": "#FFFFFF", "width": 20})
txtSearchLastName.pack(side="left", padx=(0, 18), ipady=3)
txtSearchLastName.bind("<KeyRelease>", search_contacts)

btnSearch = tk.Button(
    search_frame, text="Search", command=search_contacts,
    font=("Segoe UI", 9, "bold"), bg="#2563EB", fg="#FFFFFF",
    activebackground="#1D4ED8", activeforeground="#FFFFFF",
    relief="flat", cursor="hand2", width=12, pady=4
)
btnSearch.pack(side="left", padx=(0, 8))

btnReset = tk.Button(
    search_frame, text="Show All", command=reset_search,
    font=("Segoe UI", 9, "bold"), bg="#E5E7EB", fg="#374151",
    activebackground="#D1D5DB", activeforeground="#111827",
    relief="flat", cursor="hand2", width=12, pady=4
)
btnReset.pack(side="left")

table_frame = tk.Frame(card, bg="#FFFFFF")
table_frame.pack(fill="both", expand=True, pady=(0, 15))

columns = ("id", "firstname", "lastname", "isknown", "email", "phone", "type", "gender", "hobbies", "birthday", "comments")
headers = ("ID", "First Name", "Last Name", "Is Known", "Email", "Phone", "Type", "Gender", "Hobbies", "Birthday", "Comments")
widths = (85, 95, 95, 65, 145, 95, 70, 70, 130, 85, 145)

tree = ttk.Treeview(table_frame, columns=columns, show="headings", height=7, selectmode="browse")
for col, header, w in zip(columns, headers, widths):
    tree.heading(col, text=header)
    tree.column(col, width=w, anchor="w")

scroll_y = ttk.Scrollbar(table_frame, orient="vertical", command=tree.yview)
scroll_x = ttk.Scrollbar(table_frame, orient="horizontal", command=tree.xview)
tree.configure(yscrollcommand=scroll_y.set, xscrollcommand=scroll_x.set)

tree.grid(row=0, column=0, sticky="nsew")
scroll_y.grid(row=0, column=1, sticky="ns")
scroll_x.grid(row=1, column=0, sticky="ew")

tree.bind("<<TreeviewSelect>>", on_row_select)

edit_frame = tk.LabelFrame(
    card, text=" Selected Contact Details ",
    font=("Segoe UI", 9, "bold"), bg="#FFFFFF", fg="#2563EB",
    padx=18, pady=12
)
edit_frame.pack(fill="x", pady=(0, 12))

tk.Label(edit_frame, text="First Name:", **label_style).grid(row=0, column=0, sticky="w", padx=(0, 8), pady=5)
txtFirstName = tk.Entry(edit_frame, **entry_style)
txtFirstName.grid(row=0, column=1, padx=(0, 20), pady=5, ipady=3)

tk.Label(edit_frame, text="Last Name:", **label_style).grid(row=1, column=0, sticky="w", padx=(0, 8), pady=5)
txtLastName = tk.Entry(edit_frame, **entry_style)
txtLastName.grid(row=1, column=1, padx=(0, 20), pady=5, ipady=3)

tk.Label(edit_frame, text="Is Known:", **label_style).grid(row=2, column=0, sticky="w", padx=(0, 8), pady=5)
is_known_var = tk.BooleanVar(value=False)
chkIsKnown = tk.Checkbutton(
    edit_frame, text="Yes", variable=is_known_var,
    font=("Segoe UI", 9), bg="#FFFFFF", fg="#111827",
    activebackground="#FFFFFF", cursor="hand2"
)
chkIsKnown.grid(row=2, column=1, sticky="w", padx=(0, 20), pady=5)

tk.Label(edit_frame, text="Email:", **label_style).grid(row=3, column=0, sticky="w", padx=(0, 8), pady=5)
txtEmail = tk.Entry(edit_frame, **entry_style)
txtEmail.grid(row=3, column=1, padx=(0, 20), pady=5, ipady=3)

tk.Label(edit_frame, text="Phone:", **label_style).grid(row=0, column=2, sticky="w", padx=(0, 8), pady=5)
txtPhone = tk.Entry(edit_frame, **entry_style)
txtPhone.grid(row=0, column=3, padx=(0, 20), pady=5, ipady=3)

tk.Label(edit_frame, text="Type:", **label_style).grid(row=1, column=2, sticky="w", padx=(0, 8), pady=5)
cmbType = ttk.Combobox(edit_frame, values=["Family", "Friend", "Work", "Other"], state="readonly", font=("Segoe UI", 9), width=20)
cmbType.current(0)
cmbType.grid(row=1, column=3, padx=(0, 20), pady=5)

tk.Label(edit_frame, text="Gender:", **label_style).grid(row=2, column=2, sticky="w", padx=(0, 8), pady=5)
cmbGender = ttk.Combobox(edit_frame, values=["Male", "Female", "Other"], state="readonly", font=("Segoe UI", 9), width=20)
cmbGender.current(0)
cmbGender.grid(row=2, column=3, padx=(0, 20), pady=5)

tk.Label(edit_frame, text="Birthday:", **label_style).grid(row=3, column=2, sticky="w", padx=(0, 8), pady=5)
calBirthday = DateEntry(
    edit_frame, width=20, font=("Segoe UI", 9),
    background="#2563EB", foreground="#FFFFFF",
    borderwidth=1, date_pattern="yyyy-mm-dd"
)
calBirthday.grid(row=3, column=3, padx=(0, 20), pady=5, ipady=2)

tk.Label(edit_frame, text="Hobbies:", **label_style).grid(row=0, column=4, sticky="nw", padx=(0, 8), pady=5)
lstHobbies = tk.Listbox(
    edit_frame, selectmode="multiple", height=3, width=22,
    font=("Segoe UI", 9), bg="#F9FAFB", fg="#111827",
    selectbackground="#2563EB", selectforeground="#FFFFFF",
    relief="solid", bd=1, exportselection=False
)
for hobby in ["Reading", "Sports", "Music", "Gaming", "Travel"]:
    lstHobbies.insert(tk.END, hobby)
lstHobbies.grid(row=0, column=5, rowspan=2, pady=5)

tk.Label(edit_frame, text="Comments:", **label_style).grid(row=2, column=4, sticky="nw", padx=(0, 8), pady=5)
txtComments = tk.Text(
    edit_frame, height=3, width=22,
    font=("Segoe UI", 9), bg="#F9FAFB", fg="#111827",
    relief="solid", bd=1, wrap="word",
    highlightthickness=1, highlightbackground="#D1D5DB", highlightcolor="#2563EB"
)
txtComments.grid(row=2, column=5, rowspan=2, pady=5)

btn_frame = tk.Frame(card, bg="#FFFFFF")
btn_frame.pack(pady=(5, 0))

btnUpdate = tk.Button(
    btn_frame, text="Update Contact", command=update_contact,
    font=("Segoe UI", 10, "bold"), bg="#2563EB", fg="#FFFFFF",
    activebackground="#1D4ED8", activeforeground="#FFFFFF",
    relief="flat", cursor="hand2", width=16, pady=7
)
btnUpdate.pack(side="left", padx=8)

btnDelete = tk.Button(
    btn_frame, text="Delete Contact", command=delete_contact,
    font=("Segoe UI", 10, "bold"), bg="#DC2626", fg="#FFFFFF",
    activebackground="#B91C1C", activeforeground="#FFFFFF",
    relief="flat", cursor="hand2", width=16, pady=7
)
btnDelete.pack(side="left", padx=8)

btnClear = tk.Button(
    btn_frame, text="Clear Selection", command=clear_selection,
    font=("Segoe UI", 10, "bold"), bg="#E5E7EB", fg="#374151",
    activebackground="#D1D5DB", activeforeground="#111827",
    relief="flat", cursor="hand2", width=16, pady=7
)
btnClear.pack(side="left", padx=8)

load_table()
screen.mainloop()