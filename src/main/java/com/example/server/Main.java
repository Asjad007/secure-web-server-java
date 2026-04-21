package com.example.server;

import com.example.server.server.SimpleHttpServer;

public class Main {
    public static void main(String[] args) {
        // Keep startup simple for the assignment: boot the server on the default local port.
        int port = 8080;
        SimpleHttpServer server = new SimpleHttpServer(port);
        server.start();
    }
}
