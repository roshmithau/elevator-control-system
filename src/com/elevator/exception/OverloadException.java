package com.elevator.exception;

/**
 * Custom exception for when the elevator exceeds its maximum capacity.
 */
public class OverloadException extends Exception {
    public OverloadException(String message) {
        super(message);
    }
}
