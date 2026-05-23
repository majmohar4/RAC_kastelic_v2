package uporabi;

import com.sun.net.httpserver.*;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.concurrent.Executors;

public class HttpStreznik2 {
    public static void main(String[] args) throws IOException {
        HttpServer server = HttpServer.create(new InetSocketAddress(8000), 0);
        server.setExecutor(Executors.newCachedThreadPool());

        server.createContext("/", exchange -> {
            byte[] bytes = "Pozdravček! Nam je fajn".getBytes("UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.createContext("/pozdravi", exchange -> {
            byte[] bytes = "ojlala, pozdravček".getBytes("UTF-8");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.createContext("/odjavi", exchange -> {
            byte[] bytes = "{\"datum\":\"danes\",\"odjava\":\"sedajle\",\"stevec\":122}".getBytes("UTF-8");
            exchange.getResponseHeaders().set("Content-Type", "application/json");
            exchange.sendResponseHeaders(200, bytes.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(bytes);
            }
        });

        server.start();
        System.out.println("Strežnik na: http://localhost:8000");
        System.out.println("  http://localhost:8000/pozdravi");
        System.out.println("  http://localhost:8000/odjavi");

        try { Thread.currentThread().join(); }
        catch (InterruptedException e) {}
    }
}