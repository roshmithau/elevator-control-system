package com.elevator.controller;

import java.util.List;
import com.elevator.model.*;

/**
 * Decides which elevator should handle a new request.
 */
public class ElevatorController {
    private final List<Elevator> elevators;

    // Constructor that accepts a list of elevators
    public ElevatorController(List<Elevator> elevators) {
        this.elevators = elevators;
    }

    /**
     * Assigns the best elevator for a request based on proximity and idle status.
     */
    public Elevator assignElevator(Request req) {
        Elevator best = null;
        int bestDistance = Integer.MAX_VALUE;

        for (Elevator e : elevators) {
            int distance = Math.abs(e.getCurrentFloor() - req.getSrc());
            if (e.getStatus() == Elevator.Status.IDLE && distance < bestDistance) {
                best = e;
                bestDistance = distance;
            }
        }

        // If no idle elevator found, pick the closest
        if (best == null) {
            for (Elevator e : elevators) {
                int distance = Math.abs(e.getCurrentFloor() - req.getSrc());
                if (distance < bestDistance) {
                    best = e;
                    bestDistance = distance;
                }
            }
        }

        System.out.println("Request " + req + " assigned to Elevator " + best.getId());
        return best;
    }
}

