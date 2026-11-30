
package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.io.OutputStream;
import java.net.InetSocketAddress;

public class App {

    public static void main(String[] args) throws Exception {
        String banner =
            "========================================\n" +
            " Welcome to DevOps CI/CD Project\n" +
            " Application: Java Maven App\n" +
            " Build Tool: Maven\n" +
            " Deployment: Jenkins Pipeline\n" +
            " Environment: Development\n" +
            " Version: 1.1\n" +
            "========================================\n";

        System.out.println(banner);

        HttpServer server = HttpServer.create(new InetSocketAddress(8080), 0);
        server.createContext("/", exchange -> {
            byte[] response = banner.getBytes();
            exchange.sendResponseHeaders(200, response.length);
            try (OutputStream os = exchange.getResponseBody()) {
                os.write(response);
            }
        });
        server.start();
        System.out.println("Server running on port 8080...");
    }
}
