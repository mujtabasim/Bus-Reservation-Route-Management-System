
package main;
import datastructures.Queue;
import datastructures.Graph;

import models.Bus;
import models.Passenger;
import models.Route;
import models.Ticket;

public class Main {

    public static void main(String[] args) {

        Bus bus = new Bus(101, "KHI-101", "Luxury", 40);

        Passenger passenger = new Passenger(
                1,
                "Ali Ahmed",
                "03001234567",
                "ali@gmail.com"
        );

        Route route = new Route(
                1,
                "Karachi",
                "Hyderabad",
                160,
                2,
                1000
        );

        Ticket ticket = new Ticket(
                1001,
                passenger,
                bus,
                route,
                5,
                1000
        );

        System.out.println("===== BUS DETAILS =====");
        System.out.println(bus);

        System.out.println("\n===== PASSENGER DETAILS =====");
        System.out.println(passenger);

        System.out.println("\n===== ROUTE DETAILS =====");
        System.out.println(route);

        System.out.println("\n===== TICKET DETAILS =====");
        System.out.println(ticket);
        System.out.println("\n===== GRAPH TESTING =====");

        Graph graph = new Graph();

        Route r1 = new Route(1, "Karachi", "Hyderabad", 160, 2, 1000);
        Route r2 = new Route(2, "Karachi", "Thatta", 100, 1.5, 700);
        Route r3 = new Route(3, "Hyderabad", "Sukkur", 330, 4, 1800);
        Route r4 = new Route(4, "Sukkur", "Multan", 430, 5, 2500);

        graph.addRoute(r1);
        graph.addRoute(r2);
        graph.addRoute(r3);
        graph.addRoute(r4);

        graph.displayGraph();

        System.out.println("\n===== QUEUE TESTING =====");

        Queue<Passenger> waitingList = new Queue<>();

        Passenger p1 = new Passenger(
                1, "Ali", "03001234567", "ali@gmail.com"
        );

        Passenger p2 = new Passenger(
                2, "Ahmed", "03111234567", "ahmed@gmail.com"
        );

        Passenger p3 = new Passenger(
                3, "Sara", "03221234567", "sara@gmail.com"
        );

        waitingList.enqueue(p1);
        waitingList.enqueue(p2);
        waitingList.enqueue(p3);

        System.out.println("Waiting List:");
        waitingList.display();

        System.out.println("\nFront Passenger:");
        System.out.println(waitingList.peek().getName());

        System.out.println("\nRemoving Passenger:");
        System.out.println(waitingList.dequeue().getName());

        System.out.println("\nUpdated Waiting List:");
        waitingList.display();

        System.out.println("\nQueue Size: " + waitingList.size());
    }
}

