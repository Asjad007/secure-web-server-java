package com.example.server.http;

public class HttpRequestParser {

    public static HttpRequest parse(String requestLine) {
        if (requestLine == null || requestLine.isBlank()) {
            return null;
        }

        String[] parts = requestLine.split(" ");
        if (parts.length != 3) {
            return null;
        }

        return new HttpRequest(parts[0], parts[1], parts[2]);
    }
}