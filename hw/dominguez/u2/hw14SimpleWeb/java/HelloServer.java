// Equivalente a helloServer.js (módulo http de Node) usando el HttpServer incluido en el JDK
import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class HelloServer {
    public static void main(String[] args) throws IOException {
        String hostname = "127.0.0.1";
        int port = 5006;

        HttpServer server = HttpServer.create(new InetSocketAddress(hostname, port), 0);
        server.createContext("/", exchange -> {
            byte[] body = "Hello, <b>Oop Developers!</b> from <i>Mateo Donminguez</i>"
                    .getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/html");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(body);
            }
        });
        server.start();
        System.out.println("Mateo's server running at http://" + hostname + ":" + port + "/");
    }
}
