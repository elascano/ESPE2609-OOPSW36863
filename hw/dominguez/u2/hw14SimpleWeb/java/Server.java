// Equivalente a Server.mjs (Express): ruta GET "/" en el puerto 4006
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class Server {
    public static void main(String[] args) throws IOException {
        int port = 4006;

        HttpServer app = HttpServer.create(new InetSocketAddress(port), 0);
        app.createContext("/", exchange -> {
            // Igual que app.get('/'): solo responde a GET en la raíz
            if (!"GET".equals(exchange.getRequestMethod()) || !"/".equals(exchange.getRequestURI().getPath())) {
                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }
            byte[] body = "Welcome to Mateo's server!".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });
        app.start();
        System.out.println("Server is running on port " + port);
    }
}
