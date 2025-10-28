package com.elevator.model;

/**
 * Represents an individual Elevator with its properties and actions.
 */
public class Elevator {

    // Possible directions for the elevator
    public enum Direction { UP, DOWN, IDLE }

    // Possible status values
    public enum Status { IDLE, MOVING, DOOR_OPEN }

    // ----- Private fields (encapsulation) -----
    private final int id;             // Unique ID of the elevator
    private int currentFloor;         // Current floor number
    private Direction direction;      // Current direction
    private final int maxCapacity;    // Maximum people the elevator can carry
    private Status status;            // Current elevator status
    private int currentLoad;          // Current number of passengers

    // ----- Constructor -----
    public Elevator(int id, int startFloor, int maxCapacity) {
        this.id = id;
        this.currentFloor = startFloor;
        this.maxCapacity = maxCapacity;
        this.currentLoad = 0;
        this.direction = Direction.IDLE;
        this.status = Status.IDLE;
    }

    // ----- Elevator Methods -----

    /** Moves the elevator up by one floor */
    public void moveUp() {
        currentFloor++;
        direction = Direction.UP;
        status = Status.MOVING;
        System.out.println("Elevator " + id + " moved UP to floor " + currentFloor);
    }

    /** Moves the elevator down by one floor */
    public void moveDown() {
        currentFloor--;
        direction = Direction.DOWN;
        status = Status.MOVING;
        System.out.println("Elevator " + id + " moved DOWN to floor " + currentFloor);
    }

    /** Opens the elevator door */
    public void openDoor() {
        status = Status.DOOR_OPEN;
        System.out.println("Elevator " + id + " door opened at floor " + currentFloor);
    }

    /** Closes the elevator door */
    public void closeDoor() {
        status = Status.IDLE;
        System.out.println("Elevator " + id + " door closed");
    }

    // inside Elevator class(validation in elevator class)

    public void boardPassengers(int count) throws com.elevator.exception.OverloadException {
    if (currentLoad + count > maxCapacity) {
        throw new com.elevator.exception.OverloadException("Elevator " + id + " overloaded!");
    }
    currentLoad += count;
    }

    public void validateFloor(int floor, int minFloor, int maxFloor)
        throws com.elevator.exception.InvalidFloorException {
    if (floor < minFloor || floor > maxFloor) {
        throw new com.elevator.exception.InvalidFloorException("Floor " + floor + " is invalid!");
    }
    }


    // ----- Getters -----
    public int getId() { return id; }
    public int getCurrentFloor() { return currentFloor; }
    public Direction getDirection() { return direction; }
    public Status getStatus() { return status; }

}
 
    

