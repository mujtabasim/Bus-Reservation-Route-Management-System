package datastructures;

import models.Route;

public class Graph {

    private static class EdgeNode {
        String destination;
        double distance;
        EdgeNode next;

        EdgeNode(String destination, double distance) {
            this.destination = destination;
            this.distance = distance;
            this.next = null;
        }
    }

    private static class VertexNode {
        String city;
        EdgeNode head;
        VertexNode next;

        VertexNode(String city) {
            this.city = city;
            this.head = null;
            this.next = null;
        }
    }

    private VertexNode head;

    public Graph() {
        head = null;
    }

    // Find a city in the graph
    private VertexNode findCity(String city) {

        VertexNode current = head;

        while (current != null) {

            if (current.city.equalsIgnoreCase(city)) {
                return current;
            }

            current = current.next;
        }

        return null;
    }

    // Add a city
    public boolean addCity(String city) {

        if (city == null || city.trim().isEmpty()) {
            return false;
        }

        if (findCity(city) != null) {
            return false;
        }

        VertexNode newCity = new VertexNode(city.trim());

        if (head == null) {
            head = newCity;
        } else {

            VertexNode current = head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newCity;
        }

        return true;
    }

    // Check whether a connection already exists
    private boolean hasConnection(VertexNode source, String destination) {

        EdgeNode current = source.head;

        while (current != null) {

            if (current.destination.equalsIgnoreCase(destination)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Add a connection between two cities
    private void addConnection(VertexNode source,
                               String destination,
                               double distance) {

        EdgeNode newEdge = new EdgeNode(destination, distance);

        if (source.head == null) {
            source.head = newEdge;
        } else {

            EdgeNode current = source.head;

            while (current.next != null) {
                current = current.next;
            }

            current.next = newEdge;
        }
    }

    // Add a bidirectional route
    public boolean addRoute(Route route) {

        if (route == null || route.getSource() == null ||
                route.getDestination() == null ||
                route.getSource().trim().isEmpty() ||
                route.getDestination().trim().isEmpty() ||
                route.getDistance() <= 0 ||
                route.getSource().equalsIgnoreCase(route.getDestination())) {

            return false;
        }

        String source = route.getSource().trim();
        String destination = route.getDestination().trim();

        VertexNode sourceNode = findCity(source);
        VertexNode destinationNode = findCity(destination);

        if (sourceNode != null && destinationNode != null) {

            if (hasConnection(sourceNode, destination) ||
                    hasConnection(destinationNode, source)) {
                return false;
            }
        }

        addCity(source);
        addCity(destination);

        sourceNode = findCity(source);
        destinationNode = findCity(destination);

        addConnection(sourceNode, destination, route.getDistance());
        addConnection(destinationNode, source, route.getDistance());

        return true;
    }

    // Display the complete graph
    public String displayGraph() {

        if (head == null) {
            return "Graph is empty.";
        }

        StringBuilder result = new StringBuilder();
        VertexNode currentVertex = head;

        while (currentVertex != null) {

            result.append(currentVertex.city).append(" -> ");

            EdgeNode currentEdge = currentVertex.head;

            while (currentEdge != null) {

                result.append(
                        currentEdge.destination +
                                " (" + currentEdge.distance + " km)"
                );

                if (currentEdge.next != null) {
                    result.append(" -> ");
                }

                currentEdge = currentEdge.next;
            }

            if (currentVertex.next != null) {
                result.append(System.lineSeparator());
            }

            currentVertex = currentVertex.next;
        }

        return result.toString();
    }
    public String BFS(String startCity) {

        VertexNode start = findCity(startCity);

        if (start == null) {
            return "Starting city not found!";
        }

        Queue<String> queue = new Queue<>();

        java.util.List<String> visited = new java.util.ArrayList<>();

        queue.enqueue(start.city);
        visited.add(start.city);
        StringBuilder traversal = new StringBuilder();

        while (!queue.isEmpty()) {

            String currentCity = queue.dequeue();

            if (traversal.length() > 0) {
                traversal.append(" -> ");
            }
            traversal.append(currentCity);

            VertexNode currentVertex = findCity(currentCity);

            EdgeNode edge = currentVertex.head;

            while (edge != null) {

                boolean alreadyVisited = false;
                for (String city : visited) {
                    if (city.equalsIgnoreCase(edge.destination)) {
                        alreadyVisited = true;
                        break;
                    }
                }

                if (!alreadyVisited) {

                    visited.add(edge.destination);

                    queue.enqueue(edge.destination);
                }

                edge = edge.next;
            }
        }

        return traversal.toString();
    }
}
