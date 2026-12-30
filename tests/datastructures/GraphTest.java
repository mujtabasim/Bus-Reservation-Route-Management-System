package datastructures;

import models.Route;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class GraphTest {

    @Test
    void shortestPathFindsTheOrderedHyderabadToIslamabadJourney() {
        Graph graph = new Graph();
        graph.addRoute(new Route(1, "Karachi", "Hyderabad", 165, 2.5, 900));
        graph.addRoute(new Route(2, "Karachi", "Lahore", 1210, 17.5, 7200));
        graph.addRoute(new Route(3, "Lahore", "Islamabad", 375, 4.5, 2600));

        assertEquals(List.of("Hyderabad", "Karachi", "Lahore", "Islamabad"),
                graph.shortestPath("hyderabad", "ISLAMABAD"));
    }

    @Test
    void shortestPathReturnsEmptyForUnknownOrDisconnectedCities() {
        Graph graph = new Graph();
        graph.addRoute(new Route(1, "Karachi", "Hyderabad", 165, 2.5, 900));
        graph.addRoute(new Route(2, "Lahore", "Islamabad", 375, 4.5, 2600));

        assertTrue(graph.shortestPath("Karachi", "Islamabad").isEmpty());
        assertTrue(graph.shortestPath("Quetta", "Islamabad").isEmpty());
    }
}
