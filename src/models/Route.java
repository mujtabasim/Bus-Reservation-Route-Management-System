
package models;

public class Route {

    private int routeId;
    private String source;
    private String destination;
    private double distance;
    private double travelTime;
    private double fare;

    public Route(int routeId, String source, String destination,
                 double distance, double travelTime, double fare) {

        this.routeId = routeId;
        this.source = source;
        this.destination = destination;
        this.distance = distance;
        this.travelTime = travelTime;
        this.fare = fare;
    }

    public int getRouteId() {
        return routeId;
    }

    public String getSource() {
        return source;
    }

    public String getDestination() {
        return destination;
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

    public void setSource(String source) {
        this.source = source;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public void setDistance(double distance) {
        if (distance > 0) {
            this.distance = distance;
        }
    }

    public void setTravelTime(double travelTime) {
        if (travelTime > 0) {
            this.travelTime = travelTime;
        }
    }

    public void setFare(double fare) {
        if (fare >= 0) {
            this.fare = fare;
        }
    }

    @Override
    public String toString() {
        return "Route ID: " + routeId +
                "\nSource: " + source +
                "\nDestination: " + destination +
                "\nDistance: " + distance + " km" +
                "\nTravel Time: " + travelTime + " hours" +
                "\nFare: Rs. " + fare;
    }
}
