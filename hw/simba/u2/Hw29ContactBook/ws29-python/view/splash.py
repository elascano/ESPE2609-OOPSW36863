import tkinter as tk
from tkinter import ttk


class ContactsBookSplash(tk.Toplevel):
    def __init__(self, parent, on_finish):
        super().__init__(parent)
        self.on_finish = on_finish
        self.title("Contacts Book")
        self.geometry("420x220")
        self.resizable(False, False)
        self.configure(bg="#1e293b")
        self._center_window(420, 220)

        tk.Label(
            self, text="CONTACTS BOOK", font=("Segoe UI", 20, "bold"),
            fg="#38bdf8", bg="#1e293b"
        ).pack(pady=(35, 5))

        tk.Label(
            self, text="ESPE - Object Oriented Programming", font=("Segoe UI", 10),
            fg="#cbd5e1", bg="#1e293b"
        ).pack(pady=(0, 20))

        self.progress = ttk.Progressbar(self, mode="indeterminate", length=300)
        self.progress.pack(pady=10)
        self.progress.start(15)

        tk.Label(
            self, text="Loading system...", font=("Segoe UI", 9),
            fg="#94a3b8", bg="#1e293b"
        ).pack(pady=5)

        self.after(2000, self._close_splash)

    def _center_window(self, w, h):
        x = (self.winfo_screenwidth() // 2) - (w // 2)
        y = (self.winfo_screenheight() // 2) - (h // 2)
        self.geometry(f"{w}x{h}+{x}+{y}")

    def _close_splash(self):
        self.progress.stop()
        self.destroy()
        self.on_finish()