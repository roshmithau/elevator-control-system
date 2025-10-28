package com.elevator.controller;

import java.util.concurrent.BlockingQueue;
import com.elevator.model.*;
import com.elevator.exception.*;

/**
 * A Runnable class that simulates an elevator moving between floors.
 */
public class ElevatorRunnable implements Runnable {
    private final Elevator elevator;
    private final BlockingQueue<Request> queue;
    private final int minFloor;
    private final int maxFloor;

    // Constructor
    public ElevatorRunnable(Elevator elevator, BlockingQueue<Request> queue, int minFloor, int maxFloor) {
        this.elevator = elevator;
        this.queue = queue;
        this.minFloor = minFloor;
        this.maxFloor = maxFloor;
    }

    /** Continuously takes requests and processes them one by one. */
    @Override
    public void run() {
        while (true) {
            try {
                Request req = queue.take(); // waits until request available

                elevator.validateFloor(req.getSrc(), minFloor, maxFloor);
                elevator.validateFloor(req.getDest(), minFloor, maxFloor);

                // Move to source
                while (elevator.getCurrentFloor() < req.getSrc()) {
                    Thread.sleep(1000); // 1 second per floor
                    elevator.moveUp();
                }
                while (elevator.getCurrentFloor() > req.getSrc()) {
                    Thread.sleep(1000);
                    elevator.moveDown();
                }

                elevator.openDoor();
                Thread.sleep(500);
                elevator.closeDoor();

                // Move to destination
                while (elevator.getCurrentFloor() < req.getDest()) {
                    Thread.sleep(1000);
                    elevator.moveUp();
                }
                while (elevator.getCurrentFloor() > req.getDest()) {
                    Thread.sleep(1000);
                    elevator.moveDown();
                }

                elevator.openDoor();
                Thread.sleep(500);
                try {
                    elevator.boardPassengers(5);
                } catch (OverloadException e) {
                    System.out.println("Error: " + e.getMessage());
                }
                elevator.closeDoor();

            } catch (InterruptedException e) {
                System.out.println("Elevator " + elevator.getId() + " stopped.");
                break;
            } catch (InvalidFloorException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }
}
