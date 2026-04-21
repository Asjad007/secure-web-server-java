package com.example.server.security;

public class InputValidator {

    public static boolean isValidName(String name) {
        // Keep the checks simple and predictable for assignment scope.
        return name != null && !name.isBlank() && name.length() <= 100;
    }

    public static boolean isValidEmail(String email) {
        return email != null
                && !email.isBlank()
                && email.length() <= 150
                && email.contains("@")
                && email.contains(".");
    }

    public static boolean isValidMessage(String message) {
        return message != null && !message.isBlank() && message.length() <= 1000;
    }
}
