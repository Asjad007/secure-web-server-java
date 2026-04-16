package com.example.server.server;

import com.example.server.http.HttpRequest;
import com.example.server.http.HttpRequestParser;
import com.example.server.http.HttpResponse;
import com.example.server.http.HttpResponseBuilder;
import com.example.server.logging.AuditLogger;
import com.example.server.routing.Router;
import com.example.server.security.RequestSizeLimiter;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.charset.StandardCharsets;

public class ClientHandler implements Runnable {
    private final Socket clientSocket;
    private final Router router = new Router();

    public ClientHandler(Socket clientSocket) {
        this.clientSocket = clientSocket;
    }

    @Override
    public void run() {
        try (
                BufferedReader reader = new BufferedReader(
                        new InputStreamReader(clientSocket.getInputStream(), StandardCharsets.UTF_8)
                );
                OutputStream outputStream = clientSocket.getOutputStream()
        ) {
            String requestLine = reader.readLine();
            System.out.println("Incoming request: " + requestLine);
            AuditLogger.log("Incoming: " + requestLine);

            HttpRequest request = HttpRequestParser.parse(requestLine);

            int contentLength = 0;
            String line;

            while ((line = reader.readLine()) != null && !line.isEmpty()) {
                if (line.startsWith("Content-Length:")) {
                    contentLength = Integer.parseInt(line.split(":", 2)[1].trim());
                }
            }

            if (contentLength > RequestSizeLimiter.MAX_POST_BODY_SIZE) {
                HttpResponse response = new HttpResponse(
                        413,
                        "Payload Too Large",
                        "text/plain; charset=UTF-8",
                        "413 Payload Too Large".getBytes(StandardCharsets.UTF_8)
                );

                AuditLogger.log(
                        clientSocket.getInetAddress() + " | " +
                        (request != null ? request.getMethod() : "UNKNOWN") + " | " +
                        (request != null ? request.getPath() : "UNKNOWN") + " | " +
                        response.getStatusCode()
                );

                outputStream.write(HttpResponseBuilder.buildResponse(response));
                outputStream.flush();
                return;
            }

            char[] bodyChars = new char[contentLength];
            if (contentLength > 0) {
                reader.read(bodyChars, 0, contentLength);
            }

            String body = new String(bodyChars);

            HttpResponse response = router.route(request, body);

            AuditLogger.log(
                    clientSocket.getInetAddress() + " | " +
                    (request != null ? request.getMethod() : "UNKNOWN") + " | " +
                    (request != null ? request.getPath() : "UNKNOWN") + " | " +
                    response.getStatusCode()
            );

            byte[] responseBytes = HttpResponseBuilder.buildResponse(response);
            outputStream.write(responseBytes);
            outputStream.flush();

        } catch (Exception e) {
            System.err.println("Client handler error: " + e.getMessage());
            AuditLogger.log("Error: " + e.getMessage());

            try {
                OutputStream outputStream = clientSocket.getOutputStream();
                HttpResponse response = new HttpResponse(
                        400,
                        "Bad Request",
                        "text/plain; charset=UTF-8",
                        "400 Bad Request".getBytes(StandardCharsets.UTF_8)
                );
                outputStream.write(HttpResponseBuilder.buildResponse(response));
                outputStream.flush();
            } catch (IOException ignored) {
            }
        } finally {
            try {
                clientSocket.close();
            } catch (IOException ignored) {
            }
        }
    }
}