package com.example.server.service;

import com.example.server.http.HttpResponse;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class StaticFileService {

    private final Path webRoot = Paths.get("www").toAbsolutePath().normalize();

    public HttpResponse serveFile(String requestPath) {
        try {
            if (requestPath.equals("/")) {
                // Treat the site root as the default homepage.
                requestPath = "/index.html";
            }

            Path filePath = webRoot.resolve(requestPath.substring(1)).normalize();

            // Normalising and checking the prefix blocks basic path traversal attempts.
            if (!filePath.startsWith(webRoot) || !Files.exists(filePath) || Files.isDirectory(filePath)) {
                return serve404();
            }

            // Only serve a small allow-list of safe static asset types.
            if (!isAllowedFileType(filePath.getFileName().toString())) {
                return new HttpResponse(
                        403,
                        "Forbidden",
                        "text/plain; charset=UTF-8",
                        "403 Forbidden".getBytes()
                );
            }

            byte[] content = Files.readAllBytes(filePath);
            String contentType = MimeTypeResolver.getMimeType(filePath.toString());

            return new HttpResponse(200, "OK", contentType, content);

        } catch (IOException e) {
            return new HttpResponse(
                    500,
                    "Internal Server Error",
                    "text/plain; charset=UTF-8",
                    "500 Internal Server Error".getBytes()
            );
        }
    }

    private boolean isAllowedFileType(String fileName) {
        String lower = fileName.toLowerCase();
        return lower.endsWith(".html")
                || lower.endsWith(".css")
                || lower.endsWith(".js")
                || lower.endsWith(".txt")
                || lower.endsWith(".png")
                || lower.endsWith(".jpg")
                || lower.endsWith(".jpeg");
    }

    private HttpResponse serve404() {
        try {
            Path notFoundPath = webRoot.resolve("404.html").normalize();
            byte[] content;

            // Prefer the custom 404 page, but keep a tiny fallback in case it is missing.
            if (Files.exists(notFoundPath)) {
                content = Files.readAllBytes(notFoundPath);
            } else {
                content = "<h1>404 Not Found</h1>".getBytes();
            }

            return new HttpResponse(404, "Not Found", "text/html; charset=UTF-8", content);

        } catch (IOException e) {
            return new HttpResponse(
                    404,
                    "Not Found",
                    "text/plain; charset=UTF-8",
                    "404 Not Found".getBytes()
            );
        }
    }
}
