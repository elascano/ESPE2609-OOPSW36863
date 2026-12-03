# Equivalente a Server.mjs (Express) usando Flask
from flask import Flask

app = Flask(__name__)
PORT = 4006


@app.get("/")
def home():
    return "Welcome to Mateo's server!"


if __name__ == "__main__":
    print(f"Server is running on port {PORT}")
    app.run(port=PORT)
