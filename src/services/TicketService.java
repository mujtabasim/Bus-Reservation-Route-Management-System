
package services;
import datastructures.Queue;
import models.Bus;
import models.Journey;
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

        if (hasActiveTicket(passengerId)) {
            System.out.println("Passenger already has an active ticket!");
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

        Ticket ticket = createTicket(passenger, bus, Journey.forRoute(route), 0);
        if (ticket != null && "WAITING".equals(ticket.getStatus())) {
            System.out.println("Bus is full! Passenger added to waiting list.");
        } else if (ticket != null) {
            System.out.println("Ticket booked successfully!");
        }
        if (ticket != null) {
            System.out.println("Ticket ID: " + ticket.getTicketId());
        }
        return ticket;
    }

    public Ticket bookJourney(int passengerId, int busId, String origin,
                              String destination, int requestedSeatNumber) {
        if (ticketCount == tickets.length || requestedSeatNumber < 0) {
            return null;
        }

        Passenger passenger = passengerService.findPassenger(passengerId);
        Bus bus = busService.searchBus(busId);
        if (passenger == null || bus == null) {
            return null;
        }
        if (hasActiveTicket(passengerId)) {
            System.out.println("Passenger already has an active ticket!");
            return null;
        }

        if (requestedSeatNumber > bus.getTotalSeats()) {
            return null;
        }
        Journey journey = routeService.findJourneyOnItinerary(
                bus.getRouteStops(), origin, destination);
        if (journey == null) {
            return null;
        }
        if (requestedSeatNumber > 0
                && (bus.getAvailableSeats() <= 0
                || isSeatBooked(bus, requestedSeatNumber))) {
            return null;
        }
        return createTicket(passenger, bus, journey, requestedSeatNumber);
    }

    public boolean hasActiveTicket(int passengerId) {
        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = tickets[i];
            if (ticket.getPassenger().getPassengerId() == passengerId
                    && ("CONFIRMED".equals(ticket.getStatus())
                    || "WAITING".equals(ticket.getStatus()))) {
                return true;
            }
        }
        return false;
    }

    private Ticket createTicket(Passenger passenger, Bus bus,
                                Journey journey, int requestedSeatNumber) {
        if (ticketCount == tickets.length) {
            return null;
        }

        int seatNumber = requestedSeatNumber;
        if (seatNumber == 0 && bus.getAvailableSeats() > 0) {
            seatNumber = findAvailableSeat(bus);
            if (seatNumber == 0) {
                return null;
            }
        }

        Ticket ticket = new Ticket(nextTicketId, passenger, bus, journey, seatNumber);
        if (seatNumber == 0) {
            ticket.setStatus("WAITING");
            waitingQueue.enqueue(ticket);
        } else {
            bus.setAvailableSeats(bus.getAvailableSeats() - 1);
        }

        tickets[ticketCount] = ticket;
        ticketCount++;
        nextTicketId++;
        return ticket;
    }

    private int findAvailableSeat(Bus bus) {
        for (int seatNumber = 1; seatNumber <= bus.getTotalSeats(); seatNumber++) {
            if (!isSeatBooked(bus, seatNumber)) {
                return seatNumber;
            }
        }
        return 0;
    }

    private boolean isSeatBooked(Bus bus, int seatNumber) {
        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = tickets[i];
            if (ticket.getBus().getBusId() == bus.getBusId()
                    && ticket.getSeatNumber() == seatNumber
                    && "CONFIRMED".equals(ticket.getStatus())) {
                return true;
            }
        }
        return false;
    }

    public boolean[] getBookedSeats(int busId) {
        Bus bus = busService.searchBus(busId);
        if (bus == null) {
            return new boolean[0];
        }
        boolean[] occupied = new boolean[bus.getTotalSeats() + 1];
        for (int seatNumber = 1; seatNumber < occupied.length; seatNumber++) {
            occupied[seatNumber] = isSeatBooked(bus, seatNumber);
        }
        return occupied;
    }

    public int getHighestBookedSeatNumber(int busId) {
        int highest = 0;
        for (int i = 0; i < ticketCount; i++) {
            Ticket ticket = tickets[i];
            if (ticket.getBus().getBusId() == busId
                    && "CONFIRMED".equals(ticket.getStatus())) {
                highest = Math.max(highest, ticket.getSeatNumber());
            }
        }
        return highest;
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

    public Ticket[] getAllTickets() {
        Ticket[] activeTickets = new Ticket[ticketCount];
        for (int i = 0; i < ticketCount; i++) {
            activeTickets[i] = tickets[i];
        }
        return activeTickets;
    }

    public Queue<Ticket> getWaitingQueue() {
        return waitingQueue;
    }

    public void cancelTicket(int ticketId) {

        for (int i = 0; i < ticketCount; i++) {

            if (tickets[i].getTicketId() == ticketId) {

                if (tickets[i].getStatus().equals("CANCELLED")) {
                    System.out.println("Ticket is already cancelled!");
                    return;
                }

                Ticket ticket = tickets[i];
                boolean wasWaiting = "WAITING".equals(ticket.getStatus());
                ticket.setStatus("CANCELLED");

                if (wasWaiting) {
                    waitingQueue.remove(ticket);
                    System.out.println("Waiting ticket cancelled successfully!");
                    return;
                }

                Bus bus = ticket.getBus();

                bus.setAvailableSeats(bus.getAvailableSeats() + 1);
                processWaitingList(bus);

                System.out.println("Ticket cancelled successfully!");
                return;
            }

        }

        System.out.println("Ticket not found!");
    }

    private void processWaitingList(Bus bus) {
        for (Ticket waitingTicket : waitingQueue.toList()) {
            if (waitingTicket.getBus().getBusId() == bus.getBusId()) {
                int seatNumber = findAvailableSeat(bus);
                if (seatNumber == 0) {
                    continue;
                }

                waitingQueue.remove(waitingTicket);
                waitingTicket.setSeatNumber(seatNumber);
                waitingTicket.setStatus("CONFIRMED");

                bus.setAvailableSeats(bus.getAvailableSeats() - 1);

                System.out.println("Waiting passenger confirmed!");
                System.out.println("Passenger: " +
                        waitingTicket.getPassenger().getName());
                System.out.println("Seat Number: " + seatNumber);

                return;
            }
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
