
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
                    System.out.println("Passenger Management Selected!");
                    break;

                case 3:
                    System.out.println("Route Management Selected!");
                    break;

                case 4:
                    System.out.println("Ticket Management Selected!");
                    break;

                case 5:
                    System.out.println("Reports and Statistics Selected!");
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
