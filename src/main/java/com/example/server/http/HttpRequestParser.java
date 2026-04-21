package com.example.server.http;

public class HttpRequestParser {

    public static HttpRequest parse(String requestLine) {
        if (requestLine == null || requestLine.isBlank()) {
            return null;
        }

        // Expected format: METHOD /path HTTP/1.1
        String[] parts = requestLine.split(" ");
        if (parts.length != 3) {
            return null;
        }

        String method = parts[0];
        String path = parts[1];
        String httpVersion = parts[2];

        // Keep the parser strict enough for the small subset of HTTP this prototype supports.
        if (!"GET".equalsIgnoreCase(method) && !"POST".equalsIgnoreCase(method)) {
            return null;
        }

        if (!path.startsWith("/")) {
            return null;
        }

        if (!httpVersion.startsWith("HTTP/")) {
            return null;
        }

        return new HttpRequest(method, path, httpVersion);
    }
}
