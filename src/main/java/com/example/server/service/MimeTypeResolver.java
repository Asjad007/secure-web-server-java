package com.example.server.service;

import java.util.Locale;

public class MimeTypeResolver {

    public static String getMimeType(String fileName) {
        // Normalise case so file extension checks stay consistent across platforms.
        String normalizedFileName = fileName.toLowerCase(Locale.ROOT);

        // A compact extension map is enough for the file types served by this project.
        if (normalizedFileName.endsWith(".html")) return "text/html; charset=UTF-8";
        if (normalizedFileName.endsWith(".css")) return "text/css; charset=UTF-8";
        if (normalizedFileName.endsWith(".js")) return "application/javascript; charset=UTF-8";
        if (normalizedFileName.endsWith(".txt")) return "text/plain; charset=UTF-8";
        if (normalizedFileName.endsWith(".png")) return "image/png";
        if (normalizedFileName.endsWith(".jpg") || normalizedFileName.endsWith(".jpeg")) return "image/jpeg";
        return "application/octet-stream";
    }
}
