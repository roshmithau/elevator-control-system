package com.elevator.main;

import com.elevator.model.*;
import com.elevator.controller.*;
import java.util.*;
import java.util.concurrent.*;

/**
 * Main class that starts the elevator simulation.
 */
public class Main {
    public static void main(String[] args) throws Exception {
        int minFloor = 1, maxFloor = 10;

        // Thread-safe shared queue for all elevators
        BlockingQueue<Request> queue = new LinkedBlockingQueue<>();

        // Create elevators
        Elevator e1 = new Elevator(1, 1, 5);
        Elevator e2 = new Elevator(2, 5, 5);
        List<Elevator> elevators = Arrays.asList(e1, e2);

        // Start threads for each elevator
        Thread t1 = new Thread(new ElevatorRunnable(e1, queue, minFloor, maxFloor));
        Thread t2 = new Thread(new ElevatorRunnable(e2, queue, minFloor, maxFloor));
        t1.start();
        t2.start();

        // Simulate incoming requests
        queue.put(new Request(2, 8));
        queue.put(new Request(7, 3));
        queue.put(new Request(1, 9));

        // Wait and then stop simulation
        Thread.sleep(20000);
        t1.interrupt();
        t2.interrupt();

        System.out.println("Simulation ended.");
    }
}
