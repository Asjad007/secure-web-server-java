package com.example.server.http;

public class HttpResponse {
    // The response is kept intentionally lightweight: status line metadata plus raw body bytes.
    private final int statusCode;
    private final String statusText;
    private final String contentType;
    private final byte[] body;

    public HttpResponse(int statusCode, String statusText, String contentType, byte[] body) {
        this.statusCode = statusCode;
        this.statusText = statusText;
        this.contentType = contentType;
        this.body = body;
    }

    public int getStatusCode() {
        return statusCode;
    }

    public String getStatusText() {
        return statusText;
    }

    public String getContentType() {
        return contentType;
    }

    public byte[] getBody() {
        return body;
    }
}
