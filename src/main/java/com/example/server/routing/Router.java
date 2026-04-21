package com.example.server.routing;

import com.example.server.http.HttpRequest;
import com.example.server.http.HttpResponse;
import com.example.server.service.FormSubmissionService;
import com.example.server.service.StaticFileService;

import java.nio.charset.StandardCharsets;

public class Router {
    // Keep routing small and explicit so the allowed behaviour is easy to audit.
    private final StaticFileService staticFileService = new StaticFileService();
    private final FormSubmissionService formService = new FormSubmissionService();

    public HttpResponse route(HttpRequest request, String body) {
        if (request == null) {
            return new HttpResponse(
                    400,
                    "Bad Request",
                    "text/plain; charset=UTF-8",
                    "400 Bad Request".getBytes()
            );
        }

        if ("GET".equalsIgnoreCase(request.getMethod())) {
            if (request.getPath().startsWith("/submit?")) {
                // Accept URL query submissions as well so the prototype supports GET and POST form handling.
                return formService.handleSubmission(request.getPath().substring("/submit?".length()));
            }

            return staticFileService.serveFile(request.getPath());
        }

        if ("POST".equalsIgnoreCase(request.getMethod())) {
            // Only the form endpoint accepts POST in this prototype.
            if ("/submit".equals(request.getPath())) {
                return formService.handleSubmission(body);
            }
        }

        return new HttpResponse(
                405,
                "Method Not Allowed",
                "text/plain; charset=UTF-8",
                "405 Method Not Allowed".getBytes(StandardCharsets.UTF_8)
        );
    }
}
