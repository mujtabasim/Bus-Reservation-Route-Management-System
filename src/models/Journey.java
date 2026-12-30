package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Journey {

    private final List<String> stops;
    private final List<Route> segments;
    private final double distance;
    private final double travelTime;
    private final double fare;

    public Journey(List<String> stops, List<Route> segments) {
        if (stops == null || segments == null || stops.size() < 2
                || segments.size() != stops.size() - 1) {
            throw new IllegalArgumentException("A journey needs one route segment between each stop.");
        }

        List<String> normalizedStops = new ArrayList<>();
        for (String stop : stops) {
            if (stop == null || stop.trim().isEmpty()) {
                throw new IllegalArgumentException("Journey stops must not be blank.");
            }
            normalizedStops.add(stop.trim());
        }

        List<Route> routeSegments = new ArrayList<>();
        double totalDistance = 0;
        double totalTravelTime = 0;
        double totalFare = 0;
        for (Route segment : segments) {
            if (segment == null) {
                throw new IllegalArgumentException("Journey segments must not be null.");
            }
            routeSegments.add(segment);
            totalDistance += segment.getDistance();
            totalTravelTime += segment.getTravelTime();
            totalFare += segment.getFare();
        }

        this.stops = Collections.unmodifiableList(normalizedStops);
        this.segments = Collections.unmodifiableList(routeSegments);
        this.distance = totalDistance;
        this.travelTime = totalTravelTime;
        this.fare = totalFare;
    }

    public static Journey forRoute(Route route) {
        if (route == null) {
            throw new IllegalArgumentException("Route must not be null.");
        }
        List<String> stops = new ArrayList<>();
        stops.add(route.getSource());
        stops.add(route.getDestination());
        return new Journey(stops, Collections.singletonList(route));
    }

    public List<String> getStops() {
        return stops;
    }

    public List<Route> getSegments() {
        return segments;
    }

    public String getOrigin() {
        return stops.get(0);
    }

    public String getDestination() {
        return stops.get(stops.size() - 1);
    }

    public double getDistance() {
        return distance;
    }

    public double getTravelTime() {
        return travelTime;
    }

    public double getFare() {
        return fare;
    }
}
