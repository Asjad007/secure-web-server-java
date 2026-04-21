package com.example.server.server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;

public class SimpleHttpServer {
    private final int port;

    public SimpleHttpServer(int port) {
        this.port = port;
    }

    public void start() {
        System.out.println("Starting server on port " + port + "...");

        try (ServerSocket serverSocket = new ServerSocket(port)) {
            System.out.println("Server started.");
            System.out.println("Open http://localhost:" + port + "/ in your browser");

            while (true) {
                // Accept each client and hand it off so one slow request does not block others.
                Socket clientSocket = serverSocket.accept();
                new Thread(new ClientHandler(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Server error: " + e.getMessage());
        }
    }
}
