package com.elevator.model;

/**
 * Represents a user request with source and destination floors.
 */
public class Request {
    private final int src;
    private final int dest;

    // Constructor
    public Request(int src, int dest) {
        this.src = src;
        this.dest = dest;
    }

    public int getSrc() { return src; }
    public int getDest() { return dest; }

    @Override
    public String toString() {
        return "Request from floor " + src + " to floor " + dest;
    }
}
