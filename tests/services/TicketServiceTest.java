package services;

import models.Bus;
import models.Passenger;
import models.Route;
import models.Ticket;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

class TicketServiceTest {

    @Test
    void selectedSeatBooksTheWholeMultiStopJourneyAndRejectsOccupiedSeats() {
        Fixture fixture = new Fixture(3, 1);

        Ticket ticket = fixture.tickets.bookJourney(
                1, 10, "Hyderabad", "Islamabad", 2);

        assertNotNull(ticket);
        assertEquals("CONFIRMED", ticket.getStatus());
        assertEquals(2, ticket.getSeatNumber());
        assertEquals(List.of("Hyderabad", "Karachi", "Lahore", "Islamabad"),
                ticket.getJourney().getStops());
        assertEquals(10_700, ticket.getFare(), 0.001);
        assertEquals(1_750, ticket.getJourney().getDistance(), 0.001);
        assertEquals(24.5, ticket.getJourney().getTravelTime(), 0.001);
        assertTrue(fixture.tickets.getBookedSeats(10)[2]);
        assertFalse(fixture.tickets.getBookedSeats(10)[1]);

        assertNull(fixture.tickets.bookJourney(
                2, 10, "Hyderabad", "Islamabad", 2));
        assertNull(fixture.tickets.bookJourney(
                2, 10, "Hyderabad", "Islamabad", 4));
        assertEquals(1, fixture.tickets.getTicketCount());
        assertEquals(2, fixture.buses.searchBus(10).getAvailableSeats());
        assertTrue(fixture.buses.updateBus(10, "BUS-0", "Coach", 4));
        assertEquals(3, fixture.buses.searchBus(10).getAvailableSeats());
        assertEquals(2, fixture.tickets.getHighestBookedSeatNumber(10));
    }

    @Test
    void confirmedTicketBlocksAnotherBusUntilThePassengerCancelsIt() {
        Fixture fixture = new Fixture(2, 2);
        Ticket first = fixture.tickets.bookJourney(
                1, 10, "Hyderabad", "Islamabad", 1);

        assertTrue(fixture.tickets.hasActiveTicket(1));
        assertNull(fixture.tickets.bookJourney(
                1, 20, "Hyderabad", "Islamabad", 1));
        assertEquals(1, fixture.tickets.getTicketCount());
        assertEquals(2, fixture.buses.searchBus(20).getAvailableSeats());

        fixture.tickets.cancelTicket(first.getTicketId());

        assertFalse(fixture.tickets.hasActiveTicket(1));
        assertNotNull(fixture.tickets.bookJourney(
                1, 20, "Hyderabad", "Islamabad", 1));
    }

    @Test
    void waitingTicketAlsoBlocksAnotherBookingUntilItIsCancelled() {
        Fixture fixture = new Fixture(1, 2);
        fixture.tickets.bookJourney(1, 10, "Hyderabad", "Islamabad", 1);
        Ticket waiting = fixture.tickets.bookJourney(
                2, 10, "Hyderabad", "Islamabad", 0);

        assertEquals("WAITING", waiting.getStatus());
        assertTrue(fixture.tickets.hasActiveTicket(2));
        assertNull(fixture.tickets.bookJourney(
                2, 20, "Hyderabad", "Islamabad", 1));
        assertEquals(1, fixture.buses.searchBus(20).getAvailableSeats());

        fixture.tickets.cancelTicket(waiting.getTicketId());

        assertFalse(fixture.tickets.hasActiveTicket(2));
        assertTrue(fixture.tickets.getWaitingQueue().isEmpty());
        assertNotNull(fixture.tickets.bookJourney(
                2, 20, "Hyderabad", "Islamabad", 1));
    }

    @Test
    void busSeatCapacityUpdatesPreserveTheBookedCount() {
        Bus bus = new Bus(1, "BUS-1", "Coach", 4);
        bus.setAvailableSeats(3);

        bus.setTotalSeats(6);

        assertEquals(1, bus.getBookedSeats());
        assertEquals(5, bus.getAvailableSeats());
    }

    @Test
    void journeyMustFollowTheBusStopsInOrder() {
        Fixture fixture = new Fixture(3, 1);

        assertNull(fixture.tickets.bookJourney(
                1, 10, "Islamabad", "Hyderabad", 1));
        assertNull(fixture.tickets.bookJourney(
                1, 10, "Karachi", "Murree", 1));
        assertEquals(0, fixture.tickets.getTicketCount());
    }

    @Test
    void cancellationPromotesTheFirstEligibleWaitingPassengerWithoutReorderingOthers() {
        Fixture fixture = new Fixture(1, 2);

        Ticket firstBusSeat = fixture.tickets.bookJourney(
                1, 10, "Hyderabad", "Islamabad", 1);
        Ticket waitingForFirstBus = fixture.tickets.bookJourney(
                2, 10, "Hyderabad", "Islamabad", 0);
        Ticket secondBusSeat = fixture.tickets.bookJourney(
                3, 20, "Hyderabad", "Islamabad", 1);
        Ticket waitingForSecondBus = fixture.tickets.bookJourney(
                4, 20, "Hyderabad", "Islamabad", 0);
        Ticket secondWaitingForFirstBus = fixture.tickets.bookJourney(
                5, 10, "Hyderabad", "Islamabad", 0);

        assertEquals(Arrays.asList(waitingForFirstBus, waitingForSecondBus,
                        secondWaitingForFirstBus),
                fixture.tickets.getWaitingQueue().toList());

        fixture.tickets.cancelTicket(secondBusSeat.getTicketId());

        assertEquals("CONFIRMED", waitingForSecondBus.getStatus());
        assertEquals(Arrays.asList(waitingForFirstBus, secondWaitingForFirstBus),
                fixture.tickets.getWaitingQueue().toList());

        fixture.tickets.cancelTicket(firstBusSeat.getTicketId());

        assertEquals("CONFIRMED", waitingForFirstBus.getStatus());
        assertEquals(List.of(secondWaitingForFirstBus),
                fixture.tickets.getWaitingQueue().toList());
    }

    @Test
    void cancellingWaitingTicketDoesNotFreeASeat() {
        Fixture fixture = new Fixture(1, 1);
        Ticket confirmed = fixture.tickets.bookJourney(
                1, 10, "Hyderabad", "Islamabad", 1);
        Ticket waiting = fixture.tickets.bookJourney(
                2, 10, "Hyderabad", "Islamabad", 0);

        fixture.tickets.cancelTicket(waiting.getTicketId());

        assertTrue(fixture.tickets.getWaitingQueue().isEmpty());
        assertEquals(0, fixture.buses.searchBus(10).getAvailableSeats());
        assertEquals(1, fixture.tickets.getBookedSeats(10)[1] ? 1 : 0);

        fixture.tickets.cancelTicket(confirmed.getTicketId());
        assertEquals(1, fixture.buses.searchBus(10).getAvailableSeats());
    }

    @Test
    void legacyDirectRouteBookingStillWorksWithoutBusItinerary() {
        BusService buses = new BusService();
        PassengerService passengers = new PassengerService();
        RouteService routes = new RouteService();
        buses.addBus(new Bus(99, "LEGACY-1", "Coach", 2));
        passengers.addPassenger(new Passenger(1, "Passenger", "03000000000", "p@example.com"));
        routes.addRoute(new Route(99, "Karachi", "Hyderabad", 165, 2.5, 900));
        TicketService tickets = new TicketService(buses, passengers, routes);

        Ticket ticket = tickets.bookTicket(1, 99, 99);

        assertNotNull(ticket);
        assertEquals(1, ticket.getSeatNumber());
        assertEquals(List.of("Karachi", "Hyderabad"), ticket.getJourney().getStops());
        assertNull(tickets.bookTicket(1, 99, 99));
    }

    private static final class Fixture {
        private final BusService buses = new BusService();
        private final PassengerService passengers = new PassengerService();
        private final RouteService routes = new RouteService();
        private final TicketService tickets;

        private Fixture(int seats, int busCount) {
            routes.addRoute(new Route(301, "Karachi", "Hyderabad", 165, 2.5, 900));
            routes.addRoute(new Route(302, "Karachi", "Lahore", 1210, 17.5, 7200));
            routes.addRoute(new Route(303, "Lahore", "Islamabad", 375, 4.5, 2600));
            routes.addRoute(new Route(304, "Islamabad", "Murree", 65, 1.8, 750));

            for (int i = 1; i <= 5; i++) {
                passengers.addPassenger(new Passenger(i, "Passenger " + i,
                        "03000000000", "p" + i + "@example.com"));
            }

            for (int i = 0; i < busCount; i++) {
                Bus bus = new Bus(10 + i * 10, "BUS-" + i, "Coach", seats);
                assertTrue(bus.setRouteStops(List.of(
                        "Hyderabad", "Karachi", "Lahore", "Islamabad")));
                assertTrue(buses.addBus(bus));
            }
            tickets = new TicketService(buses, passengers, routes);
        }
    }
}
