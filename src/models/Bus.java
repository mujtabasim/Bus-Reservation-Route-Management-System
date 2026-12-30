package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Bus {

    private int busId;
    private String busNumber;
    private String busType;
    private int totalSeats;
    private int availableSeats;
    private List<String> routeStops;

    public Bus(int busId, String busNumber, String busType, int totalSeats) {
        this.busId = busId;
        this.busNumber = busNumber;
        this.busType = busType;
        this.totalSeats = totalSeats;
        this.availableSeats = totalSeats;
        this.routeStops = new ArrayList<>();
    }

    public int getBusId() {
        return busId;
    }

    public String getBusNumber() {
        return busNumber;
    }

    public String getBusType() {
        return busType;
    }

    public int getTotalSeats() {
        return totalSeats;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public List<String> getRouteStops() {
        return Collections.unmodifiableList(new ArrayList<>(routeStops));
    }

    public boolean setRouteStops(List<String> stops) {
        if (stops == null || stops.size() < 2) {
            return false;
        }

        List<String> normalizedStops = new ArrayList<>();
        for (String stop : stops) {
            if (stop == null || stop.trim().isEmpty()) {
                return false;
            }
            String normalized = stop.trim();
            for (String existing : normalizedStops) {
                if (existing.equalsIgnoreCase(normalized)) {
                    return false;
                }
            }
            normalizedStops.add(normalized);
        }

        routeStops = normalizedStops;
        return true;
    }

    public void setBusNumber(String busNumber) {
        this.busNumber = busNumber;
    }

    public void setBusType(String busType) {
        this.busType = busType;
    }

    public void setTotalSeats(int totalSeats) {
        int bookedSeats = getBookedSeats();
        if (totalSeats >= 0 && totalSeats >= bookedSeats) {
            this.totalSeats = totalSeats;
            this.availableSeats = totalSeats - bookedSeats;
        }
    }

    public void setAvailableSeats(int availableSeats) {
        if (availableSeats >= 0 && availableSeats <= totalSeats) {
            this.availableSeats = availableSeats;
        }
    }

    public int getBookedSeats() {
        return totalSeats - availableSeats;
    }

    @Override
    public String toString() {
        return "Bus ID: " + busId +
                "\nBus Number: " + busNumber +
                "\nBus Type: " + busType +
                "\nTotal Seats: " + totalSeats +
                "\nAvailable Seats: " + availableSeats;
    }
}
