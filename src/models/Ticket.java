
package models;

public class Ticket {

    private int ticketId;
    private Passenger passenger;
    private Bus bus;
    private Route route;
    private Journey journey;
    private int seatNumber;
    private double fare;
    private String status;

    public Ticket(int ticketId, Passenger passenger, Bus bus,
                  Route route, int seatNumber, double fare) {

        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.route = route;
        this.journey = Journey.forRoute(route);
        this.seatNumber = seatNumber;
        this.fare = fare;
        this.status = "CONFIRMED";
    }

    public Ticket(int ticketId, Passenger passenger, Bus bus,
                  Journey journey, int seatNumber) {
        this.ticketId = ticketId;
        this.passenger = passenger;
        this.bus = bus;
        this.journey = journey;
        this.route = journey.getSegments().get(0);
        this.seatNumber = seatNumber;
        this.fare = journey.getFare();
        this.status = "CONFIRMED";
    }

    public int getTicketId() {
        return ticketId;
    }

    public Passenger getPassenger() {
        return passenger;
    }

    public Bus getBus() {
        return bus;
    }

    public Route getRoute() {
        return route;
    }

    public Journey getJourney() {
        return journey;
    }

    public int getSeatNumber() {
        return seatNumber;
    }

    public double getFare() {
        return fare;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        if (status.equals("CONFIRMED") ||
                status.equals("CANCELLED") ||
                status.equals("WAITING")) {

            this.status = status;
        }
    }
    public void setSeatNumber(int seatNumber) {
        if (seatNumber >= 0) {
            this.seatNumber = seatNumber;
        }
    }

    @Override
    public String toString() {
        return "Ticket ID: " + ticketId +
                "\nPassenger: " + passenger.getName() +
                "\nBus: " + bus.getBusNumber() +
                "\nRoute: " + journey.getOrigin() + " to " + journey.getDestination() +
                "\nStops: " + String.join(" -> ", journey.getStops()) +
                "\nSeat Number: " + seatNumber +
                "\nFare: Rs. " + fare +
                "\nStatus: " + status;
    }
}
