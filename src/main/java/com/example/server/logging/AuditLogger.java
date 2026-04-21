package com.example.server.logging;

import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;

public class AuditLogger {

    private static final String LOG_FILE = "logs/server.log";

    public static void logInfo(String message) {
        log("INFO", message);
    }

    public static void logWarning(String message) {
        log("WARN", message);
    }

    public static void logError(String message) {
        log("ERROR", message);
    }

    public static void log(String message) {
        logInfo(message);
    }

    private static synchronized void log(String level, String message) {
        // Synchronised writes avoid log lines being interleaved by concurrent request threads.
        try (FileWriter writer = new FileWriter(LOG_FILE, true)) {
            writer.write(LocalDateTime.now() + " | " + level + " | " + message + System.lineSeparator());
        } catch (IOException e) {
            System.err.println("Logging failed: " + e.getMessage());
        }
    }
}
