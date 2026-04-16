package com.example.server.routing;

import com.example.server.http.HttpRequest;
import com.example.server.http.HttpResponse;
import com.example.server.service.FormSubmissionService;
import com.example.server.service.StaticFileService;

public class Router {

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
            return staticFileService.serveFile(request.getPath());
        }

        if ("POST".equalsIgnoreCase(request.getMethod())) {
            if ("/submit".equals(request.getPath())) {
                return formService.handleSubmission(body);
            }
        }

        return new HttpResponse(
                405,
                "Method Not Allowed",
                "text/plain; charset=UTF-8",
                "405 Method Not Allowed".getBytes()
        );
    }
}