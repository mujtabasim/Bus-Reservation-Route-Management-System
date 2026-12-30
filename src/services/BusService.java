
package services;
import java.util.List;
import algorithms.MergeSort;
import algorithms.BinarySearch;
import models.Bus;
import algorithms.LinearSearch;
import algorithms.QuickSort;

public class BusService {

    private Bus[] buses;
    private int busCount;

    public BusService() {
        buses = new Bus[100];
        busCount = 0;
    }

    public boolean addBus(Bus bus) {

        if (bus == null || busCount == buses.length) {
            return false;
        }

        if (searchBus(bus.getBusId()) != null) {
            return false;
        }

        buses[busCount] = bus;
        busCount++;

        return true;
    }

    public void displayBuses() {

        if (busCount == 0) {
            System.out.println("No buses available!");
            return;
        }

        System.out.println("\n===== BUS RECORDS =====");

        for (int i = 0; i < busCount; i++) {
            System.out.println(buses[i]);
            System.out.println("--------------------");
        }
    }

    public Bus searchBus(int busId) {

        Bus[] activeBuses = getAllBuses();

        return LinearSearch.search(activeBuses, busId);
    }

    public Bus[] getAllBuses() {

        Bus[] activeBuses = new Bus[busCount];

        for (int i = 0; i < busCount; i++) {
            activeBuses[i] = buses[i];
        }

        return activeBuses;
    }

    public int getBusCount() {
        return busCount;
    }


    public boolean updateBus(int busId, String busNumber, String busType, int totalSeats) {

        Bus bus = searchBus(busId);

        if (bus == null) {
            return false;
        }

        bus.setBusNumber(busNumber);
        bus.setBusType(busType);
        bus.setTotalSeats(totalSeats);

        return true;
    }

    public boolean updateBusItinerary(int busId, List<String> stops) {
        Bus bus = searchBus(busId);
        return bus != null && bus.setRouteStops(stops);
    }


    public boolean deleteBus(int busId) {

        int index = -1;

        for (int i = 0; i < busCount; i++) {

            if (buses[i].getBusId() == busId) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        for (int i = index; i < busCount - 1; i++) {
            buses[i] = buses[i + 1];
        }

        buses[busCount - 1] = null;
        busCount--;

        return true;
    }
    public void displaySortedBuses() {

        if (busCount == 0) {
            System.out.println("No buses available!");
            return;
        }

        Bus[] sortedBuses = getAllBuses();

        MergeSort.sort(sortedBuses);

        System.out.println("\n===== BUSES SORTED BY ID =====");

        for (Bus bus : sortedBuses) {
            System.out.println(bus);
        }
    }

    public Bus searchBusBinary(int busId) {

        Bus[] sortedBuses = getAllBuses();

        MergeSort.sort(sortedBuses);

        Bus bus = BinarySearch.search(sortedBuses, busId);

        if (bus != null) {
            System.out.println("Bus Found Using Binary Search!");
            return bus;
        }

        System.out.println("Bus not found!");
        return null;
    }

    public void displayBusesQuickSort() {

        if (busCount == 0) {
            System.out.println("No buses available!");
            return;
        }

        Bus[] sortedBuses = getAllBuses();

        QuickSort.sort(sortedBuses);

        System.out.println("\n===== BUSES SORTED USING QUICK SORT =====");

        for (Bus bus : sortedBuses) {
            System.out.println(bus);
        }
    }

}
