package com.example.server.http;

import java.nio.charset.StandardCharsets;

public class HttpResponseBuilder {

    public static byte[] buildResponse(HttpResponse response) {
        byte[] bodyBytes = response.getBody();

        String headers = "HTTP/1.1 " + response.getStatusCode() + " " + response.getStatusText() + "\r\n" +
                "Content-Type: " + response.getContentType() + "\r\n" +
                "Content-Length: " + bodyBytes.length + "\r\n" +
                "Connection: close\r\n" +
                "\r\n";

        byte[] headerBytes = headers.getBytes(StandardCharsets.UTF_8);
        byte[] fullResponse = new byte[headerBytes.length + bodyBytes.length];

        System.arraycopy(headerBytes, 0, fullResponse, 0, headerBytes.length);
        System.arraycopy(bodyBytes, 0, fullResponse, headerBytes.length, bodyBytes.length);

        return fullResponse;
    }
}