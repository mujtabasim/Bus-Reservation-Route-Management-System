
package main;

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
    }
}

