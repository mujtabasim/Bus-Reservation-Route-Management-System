
package services;

import models.Route;
import datastructures.Graph;
import algorithms.MergeSort;
import algorithms.BinarySearch;
import models.Journey;

import java.util.ArrayList;
import java.util.List;

public class RouteService {

    private Route[] routes;
    private int routeCount;
    private Graph graph;

    public RouteService() {
        routes = new Route[100];
        routeCount = 0;
        graph = new Graph();
    }

    public boolean addRoute(Route route) {

        if (route == null || routeCount == routes.length) {
            return false;
        }

        for (int i = 0; i < routeCount; i++) {
            if (routes[i].getRouteId() == route.getRouteId()) {
                return false;
            }
        }

        routes[routeCount] = route;
        routeCount++;

        graph.addRoute(route);

        return true;
    }

    public void displayRoutes() {

        if (routeCount == 0) {
            System.out.println("No routes available!");
            return;
        }

        System.out.println("\n===== ROUTE RECORDS =====");

        for (int i = 0; i < routeCount; i++) {
            System.out.println(routes[i]);
            System.out.println("--------------------");
        }
    }

    public void displayRouteGraph() {
        System.out.println(graph.displayGraph());
    }

    public void searchRoute(int routeId) {

        for (int i = 0; i < routeCount; i++) {

            if (routes[i].getRouteId() == routeId) {
                System.out.println("Route Found!");
                System.out.println(routes[i]);
                return;
            }
        }

        System.out.println("Route Not Found!");
    }

    public void displayBFS(String startingCity) {
        String traversal = graph.BFS(startingCity);
        if ("Starting city not found!".equals(traversal)) {
            System.out.println(traversal);
        } else {
            System.out.println("BFS Traversal:");
            System.out.println(traversal.replace(" -> ", " "));
        }
    }

    public int getRouteCount() {
        return routeCount;
    }

    public Route[] getAllRoutes() {
        Route[] activeRoutes = new Route[routeCount];
        for (int i = 0; i < routeCount; i++) {
            activeRoutes[i] = routes[i];
        }
        return activeRoutes;
    }

    public Graph getGraph() {
        return graph;
    }

    public Journey findJourney(String source, String destination) {
        return journeyFromStops(graph.shortestPath(source, destination));
    }

    public Journey findJourneyOnItinerary(List<String> itinerary,
                                          String source,
                                          String destination) {
        if (itinerary == null || source == null || destination == null) {
            return null;
        }

        int sourceIndex = indexOfCity(itinerary, source);
        int destinationIndex = indexOfCity(itinerary, destination);
        if (sourceIndex < 0 || destinationIndex <= sourceIndex) {
            return null;
        }

        return journeyFromStops(new ArrayList<>(
                itinerary.subList(sourceIndex, destinationIndex + 1)));
    }

    private Journey journeyFromStops(List<String> stops) {
        if (stops == null || stops.size() < 2) {
            return null;
        }

        List<Route> segments = new ArrayList<>();
        for (int i = 0; i < stops.size() - 1; i++) {
            Route route = findRouteBetween(stops.get(i), stops.get(i + 1));
            if (route == null) {
                return null;
            }
            segments.add(route);
        }
        return new Journey(stops, segments);
    }

    private Route findRouteBetween(String source, String destination) {
        for (Route route : routes) {
            if (route == null) {
                break;
            }
            if (route.getSource().equalsIgnoreCase(source)
                    && route.getDestination().equalsIgnoreCase(destination)) {
                return route;
            }
            if (route.getSource().equalsIgnoreCase(destination)
                    && route.getDestination().equalsIgnoreCase(source)) {
                return new Route(route.getRouteId(), source, destination,
                        route.getDistance(), route.getTravelTime(), route.getFare());
            }
        }
        return null;
    }

    private int indexOfCity(List<String> cities, String city) {
        for (int i = 0; i < cities.size(); i++) {
            if (cities.get(i) != null && cities.get(i).equalsIgnoreCase(city)) {
                return i;
            }
        }
        return -1;
    }

    public Route findRoute(int routeId) {

        for (int i = 0; i < routeCount; i++) {

            if (routes[i].getRouteId() == routeId) {
                return routes[i];
            }
        }

        return null;
    }

    // Binary Search for Route by Route ID
    public void searchRouteBinary(int routeId) {

        Route[] sortedRoutes = new Route[routeCount];

        // Copy routes into a new array
        for (int i = 0; i < routeCount; i++) {
            sortedRoutes[i] = routes[i];
        }

        // Sort routes by Route ID
        MergeSort.sortRoutes(sortedRoutes);

        // Perform Binary Search
        Route foundRoute = BinarySearch.search(sortedRoutes, routeId);

        if (foundRoute != null) {
            System.out.println("\nRoute Found!");
            System.out.println(foundRoute);
        } else {
            System.out.println("\nRoute Not Found!");
        }
    }

    public void displaySortedRoutes() {

        if (routeCount == 0) {
            System.out.println("No routes available!");
            return;
        }

        Route[] sortedRoutes = new Route[routeCount];

        for (int i = 0; i < routeCount; i++) {
            sortedRoutes[i] = routes[i];
        }

        MergeSort.sortRoutes(sortedRoutes);

        System.out.println("\n===== ROUTES SORTED BY MERGE SORT =====");

        for (int i = 0; i < sortedRoutes.length; i++) {
            System.out.println(sortedRoutes[i]);
            System.out.println("--------------------");
        }
    }

}