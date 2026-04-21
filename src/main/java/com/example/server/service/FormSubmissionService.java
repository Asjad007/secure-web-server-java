package com.example.server.service;

import com.example.server.http.HttpResponse;
import com.example.server.security.InputValidator;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class FormSubmissionService {

    private final String filePath = "data/submissions.csv";

    public HttpResponse handleSubmission(String body) {
        try {
            if (body == null || body.isBlank()) {
                return badRequest("Invalid form submission");
            }

            // Pull the expected fields out of the URL-encoded request body.
            String name = getValue(body, "name");
            String email = getValue(body, "email");
            String message = getValue(body, "message");

            if (!InputValidator.isValidName(name)) {
                return badRequest("Invalid name");
            }

            if (!InputValidator.isValidEmail(email)) {
                return badRequest("Invalid email");
            }

            
            if (!InputValidator.isValidMessage(message)) {
                return badRequest("Invalid message");
            }

            // Escape quotes before writing CSV so user input cannot break the row structure.
            String safeName = escapeCsv(name);
            String safeEmail = escapeCsv(email);
            String safeMessage = escapeCsv(message);

            String record = String.format(
                    "\"%s\",\"%s\",\"%s\",\"%s\"%n",
                    LocalDateTime.now(),
                    safeName,
                    safeEmail,
                    safeMessage
            );

            try (FileWriter writer = new FileWriter(filePath, true)) {
                // Append each submission as a single CSV row for easy inspection later.
                writer.write(record);
            }

            byte[] successPage = java.nio.file.Files.readAllBytes(
                    java.nio.file.Paths.get("www/form/success.html")
            );

            return new HttpResponse(200, "OK", "text/html; charset=UTF-8", successPage);

        } catch (IOException e) {
            return new HttpResponse(
                    500,
                    "Internal Server Error",
                    "text/plain; charset=UTF-8",
                    "500 Internal Server Error".getBytes()
            );
        }
    }

    private String getValue(String body, String key) {
        for (String pair : body.split("&")) {
            String[] parts = pair.split("=", 2);
            if (parts.length == 2 && parts[0].equals(key)) {
                return decode(parts[1]);
            }
        }
        return "";
    }

    private String decode(String value) {
        // Browser form data arrives URL-encoded, so decode it before validation/storage.
        return java.net.URLDecoder.decode(value, java.nio.charset.StandardCharsets.UTF_8);
    }

    private String escapeCsv(String value) {
        return value.replace("\"", "\"\"");
    }

    private HttpResponse badRequest(String message) {
        return new HttpResponse(
                400,
                "Bad Request",
                "text/plain; charset=UTF-8",
                message.getBytes()
        );
    }
}
