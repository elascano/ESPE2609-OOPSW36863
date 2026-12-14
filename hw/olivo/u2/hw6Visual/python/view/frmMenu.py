import tkinter as tk
import subprocess
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent.parent))


def close_app():
    screen.destroy()


def open_view(script_name: str):
    script_path = Path(__file__).resolve().parent / script_name
    screen.destroy()
    subprocess.Popen([sys.executable, str(script_path)])


def create_menu(root: tk.Tk):
    menubar = tk.Menu(root)

    contacts_menu = tk.Menu(menubar, tearoff=0)
    contacts_menu.add_command(label="Add Contact", command=lambda: open_view("frmAddContact.py"))
    contacts_menu.add_command(label="Manage Contacts", command=lambda: open_view("frmShowContact.py"))
    contacts_menu.add_separator()
    contacts_menu.add_command(label="Exit", command=close_app)

    menubar.add_cascade(label="Contacts", menu=contacts_menu)
    root.config(menu=menubar)


screen_width = 720
screen_height = 480

screen = tk.Tk()
screen.title("Contact Management System - Menu")
screen.resizable(False, False)
screen.configure(bg="#F3F4F6")
screen.protocol("WM_DELETE_WINDOW", close_app)

x = (screen.winfo_screenwidth() // 2) - (screen_width // 2)
y = (screen.winfo_screenheight() // 2) - (screen_height // 2)
screen.geometry(f"{screen_width}x{screen_height}+{x}+{y}")

create_menu(screen)

card = tk.Frame(
    screen,
    bg="#FFFFFF",
    padx=45,
    pady=35,
    highlightbackground="#E5E7EB",
    highlightthickness=1
)
card.place(relx=0.5, rely=0.5, anchor="center")

lblTitle = tk.Label(
    card,
    text="Contact Management System",
    font=("Segoe UI", 20, "bold"),
    bg="#FFFFFF",
    fg="#111827"
)
lblTitle.pack(pady=(0, 6))

lblSubtitle = tk.Label(
    card,
    text="Main Menu",
    font=("Segoe UI", 13, "bold"),
    bg="#FFFFFF",
    fg="#2563EB"
)
lblSubtitle.pack(pady=(0, 4))

lblInstructions = tk.Label(
    card,
    text="Use the top menu or select an option below:",
    font=("Segoe UI", 10),
    bg="#FFFFFF",
    fg="#6B7280"
)
lblInstructions.pack(pady=(0, 24))

btnAdd = tk.Button(
    card,
    text="Add Contact",
    command=lambda: open_view("frmAddContact.py"),
    font=("Segoe UI", 10, "bold"),
    bg="#2563EB",
    fg="#FFFFFF",
    activebackground="#1D4ED8",
    activeforeground="#FFFFFF",
    relief="flat",
    cursor="hand2",
    width=24,
    pady=9
)
btnAdd.pack(pady=(0, 12))

btnManage = tk.Button(
    card,
    text="Manage Contacts",
    command=lambda: open_view("frmShowContact.py"),
    font=("Segoe UI", 10, "bold"),
    bg="#E5E7EB",
    fg="#374151",
    activebackground="#D1D5DB",
    activeforeground="#111827",
    relief="flat",
    cursor="hand2",
    width=24,
    pady=9
)
btnManage.pack()

screen.mainloop()