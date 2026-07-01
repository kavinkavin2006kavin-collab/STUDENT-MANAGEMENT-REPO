package com.example.sms.exception;

/**
 * ResourceNotFoundException.java
 * -----------------------------------------------------
 * A custom exception we throw when a requested Student
 * (by ID) does not exist in the database.
 *
 * It is caught by GlobalExceptionHandler and turned into
 * a clean JSON error response (instead of an ugly stack
 * trace being sent to the frontend).
 * -----------------------------------------------------
 */
public class ResourceNotFoundException extends RuntimeException {
    public ResourceNotFoundException(String message) {
        super(message);
    }
}
