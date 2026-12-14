from controllers.keyboard_controller import KeyboardController
from models.keyboard_model import KeyboardModel
from views.keyboard_view import KeyboardView

if __name__ == "__main__":
    model = KeyboardModel()
    KeyboardController(model, KeyboardView()).run()
    model.close()
