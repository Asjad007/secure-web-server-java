package com.example.server.security;

public class RequestSizeLimiter {
    // Small fixed limit is enough for the demo form and helps reduce abuse risk.
    public static final int MAX_POST_BODY_SIZE = 4096;
}
