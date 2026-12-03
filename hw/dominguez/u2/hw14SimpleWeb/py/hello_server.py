# Equivalente a helloServer.js (módulo http de Node) usando la librería estándar de Python
from http.server import BaseHTTPRequestHandler, HTTPServer

HOSTNAME = "127.0.0.1"
PORT = 5006


class HelloHandler(BaseHTTPRequestHandler):
    def do_GET(self):
        body = "Hello, <b>Oop Developers!</b> from <i>Mateo Donminguez</i>".encode("utf-8")
        self.send_response(200)
        self.send_header("Content-Type", "text/html")
        self.send_header("Content-Length", str(len(body)))
        self.end_headers()
        self.wfile.write(body)


if __name__ == "__main__":
    server = HTTPServer((HOSTNAME, PORT), HelloHandler)
    print(f"Mateo's server running at http://{HOSTNAME}:{PORT}/")
    try:
        server.serve_forever()
    except KeyboardInterrupt:
        server.server_close()
