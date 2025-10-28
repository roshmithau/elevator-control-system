package com.elevator.exception;

/** Thrown when a floor number is outside the valid range. */
public class InvalidFloorException extends Exception {
    public InvalidFloorException(String msg) { super(msg); }
}
