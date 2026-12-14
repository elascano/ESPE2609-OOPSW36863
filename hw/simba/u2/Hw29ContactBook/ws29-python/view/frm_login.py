import tkinter as tk
from tkinter import messagebox


class FrmLogin(tk.Toplevel):
    def __init__(self, parent, on_login_success):
        super().__init__(parent)
        self.on_login_success = on_login_success
        self.title("Login - Contact Book")
        self.geometry("360x260")
        self.resizable(False, False)
        self._center_window(360, 260)
        self.protocol("WM_DELETE_WINDOW", parent.destroy)

        tk.Label(self, text="User Login", font=("Segoe UI", 16, "bold")).pack(pady=15)

        frame = tk.Frame(self)
        frame.pack(pady=5)

        tk.Label(frame, text="Username:", font=("Segoe UI", 10)).grid(row=0, column=0, sticky="e", padx=5, pady=8)
        self.txt_user = tk.Entry(frame, width=22)
        self.txt_user.insert(0, "danilo")
        self.txt_user.grid(row=0, column=1, padx=5, pady=8)

        tk.Label(frame, text="Password:", font=("Segoe UI", 10)).grid(row=1, column=0, sticky="e", padx=5, pady=8)
        self.txt_pass = tk.Entry(frame, width=22, show="*")
        self.txt_pass.insert(0, "1234")
        self.txt_pass.grid(row=1, column=1, padx=5, pady=8)

        tk.Button(
            self, text="Accept", width=15, bg="#0284c7", fg="white",
            font=("Segoe UI", 10, "bold"), command=self._validate_login
        ).pack(pady=20)

    def _center_window(self, w, h):
        x = (self.winfo_screenwidth() // 2) - (w // 2)
        y = (self.winfo_screenheight() // 2) - (h // 2)
        self.geometry(f"{w}x{h}+{x}+{y}")

    def _validate_login(self):
        user = self.txt_user.get().strip()
        pwd = self.txt_pass.get().strip()
        if (user == "danilo" and pwd == "1234") or (user == "admin" and pwd == "1234"):
            self.destroy()
            self.on_login_success()
        else:
            messagebox.showerror("Error", "Invalid username or password")