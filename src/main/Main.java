
package main;

import java.util.Scanner;

import models.Bus;
import models.Passenger;
import models.Route;
import models.Ticket;

import services.BusService;
import services.PassengerService;
import services.RouteService;
import services.TicketService;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        BusService busService = new BusService();
        PassengerService passengerService = new PassengerService();
        RouteService routeService = new RouteService();

        TicketService ticketService = new TicketService(
                busService, passengerService, routeService
        );

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("        SMARTBUS SYSTEM");
            System.out.println("================================");
            System.out.println("1. Bus Management");
            System.out.println("2. Passenger Management");
            System.out.println("3. Route Management");
            System.out.println("4. Ticket Management");
            System.out.println("5. Reports and Statistics");
            System.out.println("0. Exit");
            System.out.println("================================");
            System.out.print("Enter your choice: ");

            choice = input.nextInt();

            switch (choice) {

                case 1:

                    int busChoice;

                    do {
                        System.out.println("\n===== BUS MANAGEMENT =====");
                        System.out.println("1. Add Bus");
                        System.out.println("2. Display All Buses");
                        System.out.println("3. Search Bus");
                        System.out.println("4. Update Bus");
                        System.out.println("5. Delete Bus");
                        System.out.println("6. Display Buses (Merge Sort)");
                        System.out.println("7. Display Buses (Quick Sort)");
                        System.out.println("8. Search Bus (Binary Search)");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        busChoice = input.nextInt();

                        switch (busChoice) {


                            case 1:

                                System.out.println("\n===== ADD NEW BUS =====");

                                System.out.print("Enter Bus ID: ");
                                int busId = input.nextInt();
                                input.nextLine();

                                System.out.print("Enter Bus Number: ");
                                String busNumber = input.nextLine();

                                System.out.print("Enter Bus Type: ");
                                String busType = input.nextLine();

                                System.out.print("Enter Total Seats: ");
                                int totalSeats = input.nextInt();

                                Bus bus = new Bus(
                                        busId,
                                        busNumber,
                                        busType,
                                        totalSeats
                                );

                                busService.addBus(bus);

                                break;


                            case 2:
                                busService.displayBuses();
                                break;

                            case 3:

                                System.out.println("\n===== SEARCH BUS =====");

                                System.out.print("Enter Bus ID: ");
                                int searchId = input.nextInt();

                                Bus foundBus = busService.searchBus(searchId);

                                if (foundBus != null) {
                                    System.out.println("\nBus Found!");
                                    System.out.println(foundBus);
                                } else {
                                    System.out.println("Bus Not Found!");
                                }

                                break;

                            case 4:

                                System.out.println("\n===== UPDATE BUS =====");

                                System.out.print("Enter Bus ID to update: ");
                                int updateId = input.nextInt();
                                input.nextLine();

                                System.out.print("Enter New Bus Number: ");
                                String newBusNumber = input.nextLine();

                                System.out.print("Enter New Bus Type: ");
                                String newBusType = input.nextLine();

                                System.out.print("Enter New Total Seats: ");
                                int newTotalSeats = input.nextInt();

                                boolean updated = busService.updateBus(
                                        updateId,
                                        newBusNumber,
                                        newBusType,
                                        newTotalSeats
                                );

                                if (updated) {
                                    System.out.println("Bus updated successfully!");
                                } else {
                                    System.out.println("Bus not found! Update failed.");
                                }

                                break;

                            case 5:

                                System.out.println("\n===== DELETE BUS =====");

                                System.out.print("Enter Bus ID to delete: ");
                                int deleteId = input.nextInt();

                                boolean deleted = busService.deleteBus(deleteId);

                                if (deleted) {
                                    System.out.println("Bus deleted successfully!");
                                } else {
                                    System.out.println("Bus not found! Delete failed.");
                                }

                                break;

                            case 6:
                                busService.displaySortedBuses();
                                break;

                            case 7:
                                busService.displayBusesQuickSort();
                                break;

                            case 8:

                                System.out.println("\n===== BINARY SEARCH BUS =====");

                                System.out.print("Enter Bus ID to search: ");
                                int binarySearchId = input.nextInt();

                                Bus foundBinaryBus = busService.searchBusBinary(binarySearchId);

                                if (foundBinaryBus != null) {
                                    System.out.println(foundBinaryBus);
                                }

                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (busChoice != 0);

                    break;


                case 2:

                    int passengerChoice;

                    do {
                        System.out.println("\n===== PASSENGER MANAGEMENT =====");
                        System.out.println("1. Add Passenger");
                        System.out.println("2. Display All Passengers");
                        System.out.println("3. Search Passenger");
                        System.out.println("4. Update Passenger");
                        System.out.println("5. Delete Passenger");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        passengerChoice = input.nextInt();

                        switch (passengerChoice) {

                            case 1:

                                System.out.println("\n===== ADD NEW PASSENGER =====");

                                System.out.print("Enter Passenger ID: ");
                                int passengerId = input.nextInt();
                                input.nextLine();

                                System.out.print("Enter Passenger Name: ");
                                String passengerName = input.nextLine();

                                System.out.print("Enter Phone Number: ");
                                String phoneNumber = input.nextLine();

                                System.out.print("Enter Email: ");
                                String email = input.nextLine();

                                Passenger passenger = new Passenger(
                                        passengerId,
                                        passengerName,
                                        phoneNumber,
                                        email
                                );

                                boolean added = passengerService.addPassenger(passenger);

                                if (added) {
                                    System.out.println("Passenger added successfully!");
                                } else {
                                    System.out.println("Passenger could not be added! ID may already exist or storage is full.");
                                }

                                break;

                            case 2:
                                passengerService.displayPassengers();
                                break;

                            case 3:
                                System.out.print("Enter Passenger ID: ");
                                int searchPassengerId = input.nextInt();

                                passengerService.searchPassenger(searchPassengerId);
                                break;

                            case 4:

                                System.out.println("\n===== UPDATE PASSENGER =====");

                                System.out.print("Enter Passenger ID to update: ");
                                int updatePassengerId = input.nextInt();
                                input.nextLine();

                                System.out.print("Enter New Name: ");
                                String newName = input.nextLine();

                                System.out.print("Enter New Phone Number: ");
                                String newPhone = input.nextLine();

                                System.out.print("Enter New Email: ");
                                String newEmail = input.nextLine();

                                boolean passengerUpdated = passengerService.updatePassenger(
                                        updatePassengerId,
                                        newName,
                                        newPhone,
                                        newEmail
                                );

                                if (passengerUpdated) {
                                    System.out.println("Passenger updated successfully!");
                                } else {
                                    System.out.println("Passenger not found! Update failed.");
                                }

                                break;

                            case 5:

                                System.out.println("\n===== DELETE PASSENGER =====");

                                System.out.print("Enter Passenger ID to delete: ");
                                int deletePassengerId = input.nextInt();

                                boolean passengerDeleted = passengerService.deletePassenger(
                                        deletePassengerId
                                );

                                if (passengerDeleted) {
                                    System.out.println("Passenger deleted successfully!");
                                } else {
                                    System.out.println("Passenger not found! Delete failed.");
                                }

                                break;

                            case 0:
                                System.out.println("Returning to Main Menu...");
                                break;

                            default:
                                System.out.println("Invalid choice!");
                        }

                    } while (passengerChoice != 0);

                    break;



                case 3:

                    int routeChoice;

                    do {
                        System.out.println("\n===== ROUTE MANAGEMENT =====");
                        System.out.println("1. Add Route");
                        System.out.println("2. Display All Routes");
                        System.out.println("3. Search Route (Linear Search)");
                        System.out.println("4. Display Route Graph");
                        System.out.println("5. BFS Traversal");
                        System.out.println("6. Display Routes (Merge Sort)");
                        System.out.println("7. Search Route (Binary Search)");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        routeChoice = input.nextInt();
                        input.nextLine();

                        switch (routeChoice) {

                            case 1:

                                System.out.println("\n===== ADD NEW ROUTE =====");

                                System.out.print("Enter Route ID: ");
                                int routeId = input.nextInt();
                                input.nextLine();

                                System.out.print("Enter Source City: ");
                                String source = input.nextLine();

                                System.out.print("Enter Destination City: ");
                                String destination = input.nextLine();

                                System.out.print("Enter Distance (km): ");
                                double distance = input.nextDouble();

                                System.out.print("Enter Travel Time (hours): ");
                                double travelTime = input.nextDouble();

                                System.out.print("Enter Fare (Rs.): ");
                                double fare = input.nextDouble();

                                Route route = new Route(
                                        routeId,
                                        source,
                                        destination,
                                        distance,
                                        travelTime,
                                        fare
                                );

                                boolean routeAdded = routeService.addRoute(route);

                                if (routeAdded) {
                                    System.out.println("Route added successfully!");
                                } else {
                                    System.out.println("Route could not be added! Check duplicate ID or storage capacity.");
                                }

                                break;

                            case 2:

                                routeService.displayRoutes();

                                break;

                            case 3:

                                System.out.println("\n===== LINEAR SEARCH ROUTE =====");

                                System.out.print("Enter Route ID: ");
                                int searchRouteId = input.nextInt();

                                routeService.searchRoute(searchRouteId);

                                break;

                            case 4:

                                System.out.println("\n===== ROUTE GRAPH =====");

                                routeService.displayRouteGraph();

                                break;

                            case 5:

                                System.out.println("\n===== BFS TRAVERSAL =====");

                                System.out.print("Enter Starting City: ");
                                String startingCity = input.nextLine();

                                routeService.displayBFS(startingCity);

                                break;

                            case 6:

                                System.out.println("\n===== MERGE SORT ROUTES =====");

                                routeService.displaySortedRoutes();

                                break;

                            case 7:

                                System.out.println("\n===== BINARY SEARCH ROUTE =====");

                                System.out.print("Enter Route ID: ");
                                int binaryRouteId = input.nextInt();

                                routeService.searchRouteBinary(binaryRouteId);

                                break;

                            case 0:

                                System.out.println("Returning to Main Menu...");

                                break;

                            default:

                                System.out.println("Invalid choice! Please try again.");
                        }

                    } while (routeChoice != 0);

                    break;


                case 4:

                    int ticketChoice;

                    do {
                        System.out.println("\n===== TICKET MANAGEMENT =====");
                        System.out.println("1. Book Ticket");
                        System.out.println("2. Display All Tickets");
                        System.out.println("3. Search Ticket");
                        System.out.println("4. Cancel Ticket");
                        System.out.println("5. Display Waiting List");
                        System.out.println("6. View Total Tickets");
                        System.out.println("0. Back to Main Menu");

                        System.out.print("Enter your choice: ");
                        ticketChoice = input.nextInt();

                        switch (ticketChoice) {

                            case 1:

                                System.out.println("\n===== BOOK TICKET =====");

                                System.out.print("Enter Passenger ID: ");
                                int passengerId = input.nextInt();

                                System.out.print("Enter Bus ID: ");
                                int busId = input.nextInt();

                                System.out.print("Enter Route ID: ");
                                int routeId = input.nextInt();

                                ticketService.bookTicket(
                                        passengerId,
                                        busId,
                                        routeId
                                );

                                break;

                            case 2:

                                System.out.println("\n===== ALL TICKETS =====");

                                ticketService.displayTickets();

                                break;

                            case 3:

                                System.out.println("\n===== SEARCH TICKET =====");

                                System.out.print("Enter Ticket ID: ");
                                int searchTicketId = input.nextInt();

                                ticketService.searchTicket(searchTicketId);

                                break;

                            case 4:

                                System.out.println("\n===== CANCEL TICKET =====");

                                System.out.print("Enter Ticket ID to cancel: ");
                                int cancelTicketId = input.nextInt();

                                ticketService.cancelTicket(cancelTicketId);

                                break;

                            case 5:

                                System.out.println("\n===== WAITING LIST =====");

                                ticketService.displayWaitingList();

                                break;

                            case 6:

                                System.out.println("\n===== TICKET STATISTICS =====");

                                System.out.println(
                                        "Total Tickets: " + ticketService.getTicketCount()
                                );

                                break;

                            case 0:

                                System.out.println("Returning to Main Menu...");

                                break;

                            default:

                                System.out.println("Invalid choice! Please try again.");
                        }

                    } while (ticketChoice != 0);

                    break;


                case 5:

                    System.out.println("\n================================");
                    System.out.println("      SMARTBUS REPORTS");
                    System.out.println("================================");

                    int totalBuses = busService.getBusCount();
                    int totalPassengers = passengerService.getPassengerCount();
                    int totalRoutes = routeService.getRouteCount();
                    int totalTickets = ticketService.getTicketCount();

                    int totalSeats = 0;
                    int availableSeats = 0;
                    int bookedSeats = 0;

                    Bus[] allBuses = busService.getAllBuses();

                    for (Bus bus : allBuses) {
                        totalSeats += bus.getTotalSeats();
                        availableSeats += bus.getAvailableSeats();
                        bookedSeats += bus.getBookedSeats();
                    }

                    System.out.println("\n===== SYSTEM SUMMARY =====");

                    System.out.println("Total Buses: " + totalBuses);
                    System.out.println("Total Passengers: " + totalPassengers);
                    System.out.println("Total Routes: " + totalRoutes);
                    System.out.println("Total Ticket Records: " + totalTickets);

                    System.out.println("\n===== SEAT STATISTICS =====");

                    System.out.println("Total Seat Capacity: " + totalSeats);
                    System.out.println("Available Seats: " + availableSeats);
                    System.out.println("Booked Seats: " + bookedSeats);

                    System.out.println("\n================================");
                    System.out.println("       END OF REPORT");
                    System.out.println("================================");

                    break;

                case 0:
                    System.out.println("Thank you for using SmartBus!");
                    break;

                default:
                    System.out.println("Invalid choice! Please try again.");
            }

        } while (choice != 0);

        input.close();
    }
}
