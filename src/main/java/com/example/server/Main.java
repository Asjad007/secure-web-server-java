package com.example.server;

import com.example.server.server.SimpleHttpServer;

public class Main {
    public static void main(String[] args) {
        int port = 8080;
        SimpleHttpServer server = new SimpleHttpServer(port);
        server.start();
    }
}