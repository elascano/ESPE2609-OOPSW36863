import sqlite3

PROFIT_MARGIN = 0.30     # sale price = cost + 30%
TAX_RATE = 0.15          # change to your country's tax rate
MIN_STOCK_TO_BLOCK = 5   # can't delete if stock >= this value


class KeyboardModel:
    """Data access and business logic."""

    def __init__(self, path="keyboards.db"):
        self.db = sqlite3.connect(path)
        self.db.execute("""
            CREATE TABLE IF NOT EXISTS keyboards (
                id INTEGER PRIMARY KEY AUTOINCREMENT,
                brand TEXT NOT NULL,
                model TEXT NOT NULL,
                cost REAL NOT NULL,
                sale_price REAL NOT NULL,
                stock INTEGER NOT NULL
            )""")

    @staticmethod
    def compute_sale_price(cost):
        return round(cost * (1 + PROFIT_MARGIN), 2)

    @staticmethod
    def compute_final_price(sale_price):
        return round(sale_price * (1 + TAX_RATE), 2)

    def create(self, brand, model, cost, stock):
        sale_price = self.compute_sale_price(cost)  # computed BEFORE saving
        with self.db:
            cur = self.db.execute(
                "INSERT INTO keyboards (brand, model, cost, sale_price, stock) "
                "VALUES (?, ?, ?, ?, ?)",
                (brand, model, cost, sale_price, stock))
        return cur.lastrowid

    def list_all(self):
        rows = self.db.execute(
            "SELECT id, brand, model, sale_price, stock FROM keyboards")
        return [self._to_dict(row) for row in rows]

    def find(self, keyboard_id):
        row = self.db.execute(
            "SELECT id, brand, model, sale_price, stock FROM keyboards "
            "WHERE id = ?", (keyboard_id,)).fetchone()
        return self._to_dict(row) if row else None

    def update(self, keyboard_id, cost, stock):
        with self.db:
            self.db.execute(
                "UPDATE keyboards SET cost = ?, sale_price = ?, stock = ? "
                "WHERE id = ?",
                (cost, self.compute_sale_price(cost), stock, keyboard_id))

    def delete(self, keyboard_id):
        """Returns 'not_found', 'blocked' or 'deleted'."""
        keyboard = self.find(keyboard_id)
        if keyboard is None:
            return "not_found"
        if keyboard["stock"] >= MIN_STOCK_TO_BLOCK:
            return "blocked"
        with self.db:
            self.db.execute("DELETE FROM keyboards WHERE id = ?", (keyboard_id,))
        return "deleted"

    def close(self):
        self.db.close()

    def _to_dict(self, row):
        keyboard_id, brand, model, sale_price, stock = row
        return {
            "id": keyboard_id, "brand": brand, "model": model,
            "sale_price": sale_price, "stock": stock,
            "final_price": self.compute_final_price(sale_price),  # NOT stored
        }
