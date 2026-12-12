
package services;
import datastructures.Queue;
import models.Bus;
import models.Passenger;
import models.Route;
import models.Ticket;

public class TicketService {

    private Ticket[] tickets;
    private int ticketCount;
    private int nextTicketId;
    private Queue<Ticket> waitingQueue;

    private BusService busService;
    private PassengerService passengerService;
    private RouteService routeService;

    public TicketService(BusService busService,
                         PassengerService passengerService,
                         RouteService routeService) {

        tickets = new Ticket[200];
        ticketCount = 0;
        nextTicketId = 1001;
        waitingQueue = new Queue<>();

        this.busService = busService;
        this.passengerService = passengerService;
        this.routeService = routeService;
    }

    public Ticket bookTicket(int passengerId, int busId, int routeId) {

        if (ticketCount == tickets.length) {
            System.out.println("Ticket capacity is full!");
            return null;
        }

        Passenger passenger =
                passengerService.findPassenger(passengerId);

        Bus bus = busService.searchBus(busId);

        Route route = routeService.findRoute(routeId);

        if (passenger == null) {
            System.out.println("Passenger not found!");
            return null;
        }

        if (bus == null) {
            System.out.println("Bus not found!");
            return null;
        }

        if (route == null) {
            System.out.println("Route not found!");
            return null;
        }

        if (bus.getAvailableSeats() <= 0) {

            Ticket ticket = new Ticket(
                    nextTicketId,
                    passenger,
                    bus,
                    route,
                    0,
                    route.getFare()
            );

            ticket.setStatus("WAITING");

            waitingQueue.enqueue(ticket);

            tickets[ticketCount] = ticket;
            ticketCount++;
            nextTicketId++;

            System.out.println("Bus is full! Passenger added to waiting list.");
            System.out.println("Ticket ID: " + ticket.getTicketId());

            return ticket;
        }

        int seatNumber = bus.getBookedSeats() + 1;

        Ticket ticket = new Ticket(
                nextTicketId,
                passenger,
                bus,
                route,
                seatNumber,
                route.getFare()
        );

        bus.setAvailableSeats(bus.getAvailableSeats() - 1);

        tickets[ticketCount] = ticket;
        ticketCount++;
        nextTicketId++;

        System.out.println("Ticket booked successfully!");
        System.out.println("Ticket ID: " + ticket.getTicketId());

        return ticket;
    }

    public void displayTickets() {

        if (ticketCount == 0) {
            System.out.println("No tickets available!");
            return;
        }

        System.out.println("\n===== TICKET RECORDS =====");

        for (int i = 0; i < ticketCount; i++) {
            System.out.println(tickets[i]);
            System.out.println("--------------------");
        }
    }

    public int getTicketCount() {
        return ticketCount;
    }

    public void cancelTicket(int ticketId) {

        for (int i = 0; i < ticketCount; i++) {

            if (tickets[i].getTicketId() == ticketId) {

                if (tickets[i].getStatus().equals("CANCELLED")) {
                    System.out.println("Ticket is already cancelled!");
                    return;
                }

                tickets[i].setStatus("CANCELLED");

                Bus bus = tickets[i].getBus();

                bus.setAvailableSeats(bus.getAvailableSeats() + 1);
                processWaitingList(bus);

                System.out.println("Ticket cancelled successfully!");
                return;
            }
        }

        System.out.println("Ticket not found!");
    }
    private void processWaitingList(Bus bus) {

        int queueSize = waitingQueue.size();

        for (int i = 0; i < queueSize; i++) {

            Ticket waitingTicket = waitingQueue.dequeue();

            if (waitingTicket.getBus().getBusId() == bus.getBusId()) {

                int seatNumber = bus.getBookedSeats() + 1;

                waitingTicket.setSeatNumber(seatNumber);
                waitingTicket.setStatus("CONFIRMED");

                bus.setAvailableSeats(bus.getAvailableSeats() - 1);

                System.out.println("Waiting passenger confirmed!");
                System.out.println("Passenger: " +
                        waitingTicket.getPassenger().getName());
                System.out.println("Seat Number: " + seatNumber);

                return;
            }

            waitingQueue.enqueue(waitingTicket);
        }
    }
    public void displayWaitingList() {

        if (waitingQueue.isEmpty()) {
            System.out.println("Waiting list is empty!");
            return;
        }

        System.out.println("\n===== WAITING LIST =====");

        waitingQueue.display();
    }

    public Ticket searchTicket(int ticketId) {

        for (int i = 0; i < ticketCount; i++) {

            if (tickets[i].getTicketId() == ticketId) {

                System.out.println("Ticket Found!");
                return tickets[i];
            }
        }

        System.out.println("Ticket not found!");
        return null;
    }
}
