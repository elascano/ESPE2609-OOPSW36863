class KeyboardView:
    """Console input and output only."""

    def ask_option(self):
        print("\n1.Create 2.List 3.Find 4.Update 5.Delete 0.Exit")
        return input("Option: ").strip()

    def ask_text(self, message):
        while True:
            value = input(message).strip()
            if value:
                return value
            print("This field is required.")

    def ask_number(self, message, kind):
        while True:
            try:
                value = kind(input(message))
                if 0 <= value < float("inf"):
                    return value
            except ValueError:
                pass
            print("Enter a valid number (0 or more).")

    def show(self, k):
        print(f"[{k['id']}] {k['brand']} {k['model']} "
              f"| price: ${k['sale_price']:.2f} "
              f"| with tax: ${k['final_price']:.2f} | stock: {k['stock']}")

    def show_list(self, keyboards):
        if not keyboards:
            self.message("No keyboards yet.")
        for keyboard in keyboards:
            self.show(keyboard)

    def message(self, text):
        print(text)
