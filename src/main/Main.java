package main;
import datastructures.Queue;
import datastructures.Graph;
import algorithms.MergeSort;
import models.Bus;
import algorithms.QuickSort;
import models.Passenger;
import models.Route;
import models.Ticket;
import algorithms.LinearSearch;
import algorithms.BinarySearch;
import services.BusService;
import services.RouteService;
import services.PassengerService;
import services.TicketService;

public class Main {

    public static void main(String[] args) {

//        Bus bus = new Bus(101, "KHI-101", "Luxury", 40);
//
//        Passenger passenger = new Passenger(
//                1,
//                "Ali Ahmed",
//                "03001234567",
//                "ali@gmail.com"
//        );
//
//        Route route = new Route(
//                1,
//                "Karachi",
//                "Hyderabad",
//                160,
//                2,
//                1000
//        );
//
//        Ticket ticket = new Ticket(
//                1001,
//                passenger,
//                bus,
//                route,
//                5,
//                1000
//        );

//        System.out.println("===== BUS DETAILS =====");
//        System.out.println(bus);
//
//        System.out.println("\n===== PASSENGER DETAILS =====");
//        System.out.println(passenger);

//        System.out.println("\n===== ROUTE DETAILS =====");
//        System.out.println(route);
//
//        System.out.println("\n===== TICKET DETAILS =====");
//        System.out.println(ticket);
//        System.out.println("\n===== GRAPH TESTING =====");
//
//        Graph graph = new Graph();
//
//        Route r1 = new Route(1, "Karachi", "Hyderabad", 160, 2, 1000);
//        Route r2 = new Route(2, "Karachi", "Thatta", 100, 1.5, 700);
//        Route r3 = new Route(3, "Hyderabad", "Sukkur", 330, 4, 1800);
//        Route r4 = new Route(4, "Sukkur", "Multan", 430, 5, 2500);
//
//        graph.addRoute(r1);
//        graph.addRoute(r2);
//        graph.addRoute(r3);
//        graph.addRoute(r4);
//
//        graph.displayGraph();
//
//        System.out.println("\n===== QUEUE TESTING =====");
//
//        Queue<Passenger> waitingList = new Queue<>();
//
//        Passenger p1 = new Passenger(
//                1, "Ali", "03001234567", "ali@gmail.com"
//        );
//
//        Passenger p2 = new Passenger(
//                2, "Ahmed", "03111234567", "ahmed@gmail.com"
//        );
//
//        Passenger p3 = new Passenger(
//                3, "Sara", "03221234567", "sara@gmail.com"
//        );
//
//        waitingList.enqueue(p1);
//        waitingList.enqueue(p2);
//        waitingList.enqueue(p3);
//
//        System.out.println("Waiting List:");
//        waitingList.display();
//
//        System.out.println("\nFront Passenger:");
//        System.out.println(waitingList.peek().getName());
//
//        System.out.println("\nRemoving Passenger:");
//        System.out.println(waitingList.dequeue().getName());
//
//        System.out.println("\nUpdated Waiting List:");
//        waitingList.display();
//
//        System.out.println("\nQueue Size: " + waitingList.size());

//        System.out.println("\n===== MERGE SORT TESTING =====");
//
//        Bus[] buses = {
//                new Bus(105, "KHI-105", "Luxury", 40),
//                new Bus(102, "KHI-102", "Standard", 35),
//                new Bus(108, "KHI-108", "Luxury", 45),
//                new Bus(101, "KHI-101", "Standard", 30),
//                new Bus(104, "KHI-104", "Luxury", 40)
//        };
//
//        System.out.println("Before Sorting:");
//
//        for (Bus bus : buses) {
//            System.out.println(bus.getBusId());
//        }
//
//        MergeSort.sort(buses);
//
//        System.out.println("\nAfter Sorting:");
//
//        for (Bus bus : buses) {
//            System.out.println(bus.getBusId());
//        }

//        System.out.println("\n===== QUICK SORT TESTING =====");
//
//        Bus[] buses = {
//                new Bus(105, "KHI-105", "Luxury", 40),
//                new Bus(102, "KHI-102", "Standard", 35),
//                new Bus(108, "KHI-108", "Luxury", 45),
//                new Bus(101, "KHI-101", "Standard", 30),
//                new Bus(104, "KHI-104", "Luxury", 40)
//        };
//
//        System.out.println("Before Sorting:");
//        for (Bus bus : buses) {
//            System.out.println(bus.getBusId());
//        }
//
//        QuickSort.sort(buses);
//
//        System.out.println("\nAfter Sorting:");
//        for (Bus bus : buses) {
//            System.out.println(bus.getBusId());
//        }

//        System.out.println("\n===== BINARY SEARCH TESTING =====");
//
//        Bus[] buses = {
//                new Bus(101, "KHI-101", "Standard", 30),
//                new Bus(102, "KHI-102", "Standard", 35),
//                new Bus(104, "KHI-104", "Luxury", 40),
//                new Bus(105, "KHI-105", "Luxury", 40),
//                new Bus(108, "KHI-108", "Luxury", 45)
//        };
//
//        int searchId = 108;
//
//        Bus result = BinarySearch.search(buses, searchId);
//
//        if (result != null) {
//            System.out.println("Bus Found!");
//            System.out.println(result);
//        } else {
//            System.out.println("Bus Not Found!");
//        }

//        System.out.println("\n===== BFS TESTING =====");
//
//        graph.BFS("Karachi");


//        System.out.println("\n===== BUS SERVICE TESTING =====");
//
//        BusService busService = new BusService();
//
//        busService.addBus(new Bus(101, "KHI-101", "Luxury", 40));
//        busService.addBus(new Bus(102, "KHI-102", "Standard", 35));
//        busService.addBus(new Bus(103, "KHI-103", "Luxury", 45));
//
//        busService.displayBuses();
//
//        System.out.println("\nSearching for Bus ID 102:");
//
//        Bus foundBus = busService.searchBus(102);
//
//        if (foundBus != null) {
//            System.out.println(foundBus);
//        } else {
//            System.out.println("Bus not found!");
//        }
//
//        System.out.println("\nTotal Buses: " + busService.getBusCount());
//
//        System.out.println("\n===== UPDATE BUS TESTING =====");
//
//        boolean updated = busService.updateBus(
//                102, "KHI-102", "Luxury", 50
//        );
//
//        if (updated) {
//            System.out.println("Bus Updated Successfully!");
//        } else {
//            System.out.println("Bus Not Found!");
//        }
//
//        busService.displayBuses();
//
//
//        System.out.println("\n===== DELETE BUS TESTING =====");
//
//        boolean deleted = busService.deleteBus(101);
//
//        if (deleted) {
//            System.out.println("Bus Deleted Successfully!");
//        } else {
//            System.out.println("Bus Not Found!");
//        }
//
//        busService.displayBuses();


//        System.out.println("\n===== ROUTE SERVICE TESTING =====");
//
//        RouteService routeService = new RouteService();
//
//        routeService.addRoute(
//                new Route(1, "Karachi", "Hyderabad", 160, 2, 1000)
//        );
//
//        routeService.addRoute(
//                new Route(2, "Karachi", "Thatta", 100, 1.5, 500)
//        );
//
//        routeService.addRoute(
//                new Route(3, "Hyderabad", "Sukkur", 330, 4, 1500)
//        );
//
//        routeService.addRoute(
//                new Route(4, "Sukkur", "Multan", 430, 5, 2000)
//        );
//
//        routeService.displayRoutes();
//
//        System.out.println("\n===== ROUTE GRAPH =====");
//        routeService.displayRouteGraph();
//
//        System.out.println("\n===== ROUTE SEARCH =====");
//        routeService.searchRoute(2);
//
//        System.out.println("\n===== ROUTE BFS =====");
//        routeService.displayBFS("Karachi");

//        System.out.println("\n===== PASSENGER SERVICE TESTING =====");
//
//        PassengerService passengerService = new PassengerService();
//
//        passengerService.addPassenger(
//                new Passenger(1, "Ali Ahmed", "03001234567", "ali@gmail.com")
//        );

//        passengerService.addPassenger(
//                new Passenger(2, "Sara Khan", "03111234567", "sara@gmail.com")
//        );
//
//        passengerService.addPassenger(
//                new Passenger(3, "Ahmed Raza", "03221234567", "ahmed@gmail.com")
//        );

//        passengerService.displayPassengers();
//
//        System.out.println("\n===== PASSENGER SEARCH =====");
//
//        Passenger foundPassenger = passengerService.searchPassenger(2);
//
//        if (foundPassenger != null) {
//            System.out.println("Passenger Found!");
//            System.out.println(foundPassenger);
//        } else {
//            System.out.println("Passenger Not Found!");
//        }
//
//        System.out.println("\n===== PASSENGER UPDATE =====");
//
//        boolean updated = passengerService.updatePassenger(
//                2, "Sara Ali", "03119999999", "saraali@gmail.com"
//        );
//
//        System.out.println(updated ? "Passenger Updated!" : "Passenger Not Found!");
//
//        System.out.println("\n===== PASSENGER DELETE =====");
//
//        boolean deleted = passengerService.deletePassenger(1);
//
//        System.out.println(deleted ? "Passenger Deleted!" : "Passenger Not Found!");
//
//        passengerService.displayPassengers();


//        System.out.println("\n===== TICKET BOOKING TESTING =====");
//
//        BusService bookingBusService = new BusService();
//        PassengerService bookingPassengerService = new PassengerService();
//        RouteService bookingRouteService = new RouteService();
//
//        bookingBusService.addBus(
//                new Bus(101, "KHI-101", "Luxury", 40)
//        );
//
//        bookingPassengerService.addPassenger(
//                new Passenger(1, "Ali Ahmed", "03001234567", "ali@gmail.com")
//        );
//
//        bookingRouteService.addRoute(
//                new Route(1, "Karachi", "Hyderabad", 160, 2, 1000)
//        );
//
//        TicketService ticketService = new TicketService(
//                bookingBusService,
//                bookingPassengerService,
//                bookingRouteService
//        );
//
//        Ticket bookedTicket = ticketService.bookTicket(1, 101, 1);
//
//        if (bookedTicket != null) {
//            System.out.println(bookedTicket);
//        }
//
//        System.out.println("\n===== UPDATED BUS SEATS =====");
//
//        Bus bus = bookingBusService.searchBus(101);
//
//        System.out.println("Total Seats: " + bus.getTotalSeats());
//        System.out.println("Available Seats: " + bus.getAvailableSeats());
//
//        ticketService.displayTickets();
//
//        System.out.println("\n===== TICKET CANCELLATION TESTING =====");
//
//        ticketService.cancelTicket(1001);
//
//        System.out.println("\n===== UPDATED BUS SEATS =====");
//
//        System.out.println("Total Seats: " + bus.getTotalSeats());
//        System.out.println("Available Seats: " + bus.getAvailableSeats());
//
//        ticketService.displayTickets();
//
//        System.out.println("\n===== WAITING LIST TESTING =====");
//
//        BusService testBusService = new BusService();
//        PassengerService testPassengerService = new PassengerService();
//        RouteService testRouteService = new RouteService();
//
//        testBusService.addBus(
//                new Bus(201, "KHI-201", "Luxury", 1)
//        );
//
//        testPassengerService.addPassenger(
//                new Passenger(11, "Ali Ahmed", "03001111111", "ali@gmail.com")
//        );
//
//        testPassengerService.addPassenger(
//                new Passenger(12, "Sara Khan", "03002222222", "sara@gmail.com")
//        );
//
//        testRouteService.addRoute(
//                new Route(11, "Karachi", "Hyderabad", 160, 2, 1000)
//        );
//
//        TicketService testTicketService = new TicketService(
//                testBusService,
//                testPassengerService,
//                testRouteService
//        );
//
//        System.out.println("\n--- First Booking ---");
//
//        testTicketService.bookTicket(11, 201, 11);
//
//        System.out.println("\n--- Second Booking ---");

//        testTicketService.bookTicket(12, 201, 11);
//
//        System.out.println("\n--- Current Waiting List ---");
//
//        testTicketService.displayWaitingList();
//
//        System.out.println("\n--- Tickets Before Cancellation ---");
//
//        testTicketService.displayTickets();
//
//        System.out.println("\n--- Cancel First Ticket ---");
//
//        testTicketService.cancelTicket(1001);
//
//        System.out.println("\n--- Waiting List After Cancellation ---");
//
//        testTicketService.displayWaitingList();
//
//        System.out.println("\n--- Tickets After Cancellation ---");
//
//        testTicketService.displayTickets();
//
//        System.out.println("\n--- Final Bus Seats ---");
//
//        Bus testBus = testBusService.searchBus(201);
//
//        System.out.println("Total Seats: " + testBus.getTotalSeats());
//        System.out.println("Available Seats: " + testBus.getAvailableSeats());
//
//        System.out.println("\n===== TICKET SEARCH TESTING =====");
//
//        Ticket searchedTicket = testTicketService.searchTicket(1002);
//
//        if (searchedTicket != null) {
//            System.out.println(searchedTicket);
//        }


//        System.out.println("\n===== MERGE SORT INTEGRATION =====");
//
//        BusService sortingService = new BusService();
//
//        sortingService.addBus(
//                new Bus(105, "KHI-105", "Standard", 40)
//        );
//
//        sortingService.addBus(
//                new Bus(102, "KHI-102", "Luxury", 45)
//        );
//
//        sortingService.addBus(
//                new Bus(108, "KHI-108", "Standard", 35)
//        );
//
//        sortingService.addBus(
//                new Bus(101, "KHI-101", "Luxury", 50)
//        );
//
//        sortingService.displaySortedBuses();
//
//        System.out.println("\n===== BINARY SEARCH INTEGRATION =====");
//
//        Bus foundBus = sortingService.searchBusBinary(108);
//
//        if (foundBus != null) {
//            System.out.println(foundBus);
//        }
//
//        System.out.println("\n===== QUICK SORT INTEGRATION =====");
//
//        sortingService.displayBusesQuickSort();

//        PassengerService passengerService = new PassengerService();
//
//        passengerService.addPassenger(
//                new Passenger(1, "Ali Ahmed", "03001234567", "ali@gmail.com")
//        );
//
//        passengerService.addPassenger(
//                new Passenger(2, "Sara Khan", "03001234568", "sara@gmail.com")
//        );
//
//        System.out.println("\n===== LINEAR SEARCH INTEGRATION =====");
//
//        Passenger foundPassenger = passengerService.searchPassenger(2);
//
//        if (foundPassenger != null) {
//            System.out.println(foundPassenger);
//        }

        RouteService routeService = new RouteService();
        routeService.addRoute(new Route(1, "Karachi", "Hyderabad", 160, 2, 1000));
        routeService.addRoute(new Route(2, "Hyderabad", "Sukkur", 330, 4, 1800));
        System.out.println("\n===== ROUTE BINARY SEARCH TESTING =====");

        routeService.searchRouteBinary(1);
        routeService.searchRouteBinary(2);

    }
}

