import tkinter as tk
from tkinter import messagebox, ttk
from tkcalendar import DateEntry
from datetime import date
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))
from controller.contactcontroller import ContactController

uri = "mongodb+srv://hjose303:Nestor19Jose@cluster0.xnckdig.mongodb.net/"
database_name = "Contacts"
controller = ContactController(uri, database_name)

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


def add_contact():
    first_name = txtFirstName.get().strip()
    last_name = txtLastName.get().strip()
    is_known = is_known_var.get()
    email = txtEmail.get().strip()
    phone = txtPhone.get().strip()
    contact_type = cmbType.get()
    gender = cmbGender.get()
    hobbies = [lstHobbies.get(i) for i in lstHobbies.curselection()]
    birthday = str(calBirthday.get_date())
    comments = txtComments.get("1.0", "end-1c").strip()

    if not first_name or not last_name:
        messagebox.showerror("Error", "First Name and Last Name are required.")
        return

    try:
        result = controller.add_contact(
            first_name, last_name, is_known, email, phone,
            contact_type, gender, hobbies, birthday, comments
        )
        if result:
            messagebox.showinfo("Success", "Contact added successfully.")
            clear_form()
        else:
            messagebox.showerror("Error", "Failed to add contact.")
    except Exception as e:
        messagebox.showerror("Error", f"An error occurred: {str(e)}")


def cancel():
    messagebox.showinfo("Cancelled", "Contact addition cancelled.")
    clear_form()


def clear_form():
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


screen_width = 860
screen_height = 680

screen = tk.Tk()
screen.title("Contact Management System")
screen.resizable(False, False)
screen.configure(bg="#F3F4F6")
screen.protocol("WM_DELETE_WINDOW", on_close)

x = (screen.winfo_screenwidth() // 2) - (screen_width // 2)
y = (screen.winfo_screenheight() // 2) - (screen_height // 2)
screen.geometry(f"{screen_width}x{screen_height}+{x}+{y}")

style = ttk.Style()
style.theme_use("clam")
style.configure("TCombobox", fieldbackground="#F9FAFB", background="#FFFFFF", padding=4)

card = tk.Frame(
    screen,
    bg="#FFFFFF",
    padx=40,
    pady=30,
    highlightbackground="#E5E7EB",
    highlightthickness=1
)
card.place(relx=0.5, rely=0.5, anchor="center")

lblTitle = tk.Label(card, text="Contact Management System", font=("Segoe UI", 20, "bold"), bg="#FFFFFF", fg="#111827")
lblTitle.pack(pady=(0, 4))

lblSubtitle = tk.Label(card, text="Add New Contact", font=("Segoe UI", 13, "bold"), bg="#FFFFFF", fg="#2563EB")
lblSubtitle.pack(pady=(0, 2))

lblInstructions = tk.Label(card, text="Please fill in the contact details below:", font=("Segoe UI", 10), bg="#FFFFFF", fg="#6B7280")
lblInstructions.pack(pady=(0, 20))

form_frame = tk.Frame(card, bg="#FFFFFF")
form_frame.pack()

label_style = {"font": ("Segoe UI", 10, "bold"), "bg": "#FFFFFF", "fg": "#374151"}
entry_style = {
    "font": ("Segoe UI", 10),
    "width": 24,
    "bg": "#F9FAFB",
    "fg": "#111827",
    "relief": "solid",
    "bd": 1,
    "highlightthickness": 1,
    "highlightbackground": "#D1D5DB",
    "highlightcolor": "#2563EB"
}

lblFirstName = tk.Label(form_frame, text="First Name:", **label_style)
lblFirstName.grid(row=0, column=0, sticky="w", padx=(0, 10), pady=8)
txtFirstName = tk.Entry(form_frame, **entry_style)
txtFirstName.grid(row=0, column=1, padx=(0, 30), pady=8, ipady=4)

lblLastName = tk.Label(form_frame, text="Last Name:", **label_style)
lblLastName.grid(row=1, column=0, sticky="w", padx=(0, 10), pady=8)
txtLastName = tk.Entry(form_frame, **entry_style)
txtLastName.grid(row=1, column=1, padx=(0, 30), pady=8, ipady=4)

lblIsKnown = tk.Label(form_frame, text="Is Known:", **label_style)
lblIsKnown.grid(row=2, column=0, sticky="w", padx=(0, 10), pady=8)
is_known_var = tk.BooleanVar(value=False)
chkIsKnown = tk.Checkbutton(
    form_frame, text="Yes", variable=is_known_var,
    font=("Segoe UI", 10), bg="#FFFFFF", fg="#111827",
    activebackground="#FFFFFF", cursor="hand2"
)
chkIsKnown.grid(row=2, column=1, sticky="w", padx=(0, 30), pady=8)

lblEmail = tk.Label(form_frame, text="Email:", **label_style)
lblEmail.grid(row=3, column=0, sticky="w", padx=(0, 10), pady=8)
txtEmail = tk.Entry(form_frame, **entry_style)
txtEmail.grid(row=3, column=1, padx=(0, 30), pady=8, ipady=4)

lblPhone = tk.Label(form_frame, text="Phone:", **label_style)
lblPhone.grid(row=4, column=0, sticky="w", padx=(0, 10), pady=8)
txtPhone = tk.Entry(form_frame, **entry_style)
txtPhone.grid(row=4, column=1, padx=(0, 30), pady=8, ipady=4)

lblType = tk.Label(form_frame, text="Type:", **label_style)
lblType.grid(row=0, column=2, sticky="w", padx=(0, 10), pady=8)
cmbType = ttk.Combobox(form_frame, values=["Family", "Friend", "Work", "Other"], state="readonly", font=("Segoe UI", 10), width=22)
cmbType.current(0)
cmbType.grid(row=0, column=3, pady=8)

lblGender = tk.Label(form_frame, text="Gender:", **label_style)
lblGender.grid(row=1, column=2, sticky="w", padx=(0, 10), pady=8)
cmbGender = ttk.Combobox(form_frame, values=["Male", "Female", "Other"], state="readonly", font=("Segoe UI", 10), width=22)
cmbGender.current(0)
cmbGender.grid(row=1, column=3, pady=8)

lblHobbies = tk.Label(form_frame, text="Hobbies:", **label_style)
lblHobbies.grid(row=2, column=2, sticky="nw", padx=(0, 10), pady=8)
lstHobbies = tk.Listbox(
    form_frame, selectmode="multiple", height=4, width=24,
    font=("Segoe UI", 10), bg="#F9FAFB", fg="#111827",
    selectbackground="#2563EB", selectforeground="#FFFFFF",
    relief="solid", bd=1, exportselection=False
)
for hobby in ["Reading", "Sports", "Music", "Gaming", "Travel"]:
    lstHobbies.insert(tk.END, hobby)
lstHobbies.grid(row=2, column=3, pady=8)

lblBirthday = tk.Label(form_frame, text="Birthday:", **label_style)
lblBirthday.grid(row=3, column=2, sticky="w", padx=(0, 10), pady=8)
calBirthday = DateEntry(
    form_frame, width=22, font=("Segoe UI", 10),
    background="#2563EB", foreground="#FFFFFF",
    borderwidth=1, date_pattern="yyyy-mm-dd"
)
calBirthday.grid(row=3, column=3, pady=8, ipady=3)

lblComments = tk.Label(form_frame, text="Comments:", **label_style)
lblComments.grid(row=4, column=2, sticky="nw", padx=(0, 10), pady=8)
txtComments = tk.Text(
    form_frame, height=4, width=24,
    font=("Segoe UI", 10), bg="#F9FAFB", fg="#111827",
    relief="solid", bd=1, wrap="word",
    highlightthickness=1, highlightbackground="#D1D5DB", highlightcolor="#2563EB"
)
txtComments.grid(row=4, column=3, pady=8)

btn_frame = tk.Frame(card, bg="#FFFFFF")
btn_frame.pack(pady=(25, 0))

btnAddContact = tk.Button(
    btn_frame, text="Add Contact", command=add_contact,
    font=("Segoe UI", 10, "bold"), bg="#2563EB", fg="#FFFFFF",
    activebackground="#1D4ED8", activeforeground="#FFFFFF",
    relief="flat", cursor="hand2", width=16, pady=8
)
btnAddContact.pack(side="left", padx=10)

btnCancel = tk.Button(
    btn_frame, text="Cancel", command=cancel,
    font=("Segoe UI", 10, "bold"), bg="#E5E7EB", fg="#374151",
    activebackground="#D1D5DB", activeforeground="#111827",
    relief="flat", cursor="hand2", width=16, pady=8
)
btnCancel.pack(side="left", padx=10)

screen.mainloop()