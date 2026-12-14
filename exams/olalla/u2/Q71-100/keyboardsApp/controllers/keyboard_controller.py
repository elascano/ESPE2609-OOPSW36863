class KeyboardController:
    """Connects the view with the model."""

    def __init__(self, model, view):
        self.model = model
        self.view = view

    def run(self):
        actions = {"1": self.create, "2": self.list_all, "3": self.find,
                   "4": self.update, "5": self.delete}
        while (option := self.view.ask_option()) != "0":
            actions.get(option, self.invalid)()

    def create(self):
        new_id = self.model.create(
            self.view.ask_text("Brand: "),
            self.view.ask_text("Model: "),
            self.view.ask_number("Cost: ", float),
            self.view.ask_number("Stock: ", int))
        self.view.message("Saved:")
        self.view.show(self.model.find(new_id))

    def list_all(self):
        self.view.show_list(self.model.list_all())

    def find(self):
        keyboard = self.model.find(self.view.ask_number("ID: ", int))
        if keyboard:
            self.view.show(keyboard)
        else:
            self.view.message("Keyboard not found.")

    def update(self):
        keyboard_id = self.view.ask_number("ID: ", int)
        if not self.model.find(keyboard_id):
            self.view.message("Keyboard not found.")
            return
        self.model.update(
            keyboard_id,
            self.view.ask_number("New cost: ", float),
            self.view.ask_number("New stock: ", int))
        self.view.show(self.model.find(keyboard_id))

    def delete(self):
        result = self.model.delete(self.view.ask_number("ID: ", int))
        self.view.message({
            "not_found": "Keyboard not found.",
            "blocked": "Cannot delete: stock is at or above the limit.",
            "deleted": "Keyboard deleted.",
        }[result])

    def invalid(self):
        self.view.message("Invalid option.")
