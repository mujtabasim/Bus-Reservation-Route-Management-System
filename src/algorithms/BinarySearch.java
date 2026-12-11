
package algorithms;

import models.Bus;

import models.Route;


public class BinarySearch {

    public static Bus search(Bus[] buses, int busId) {

        if (buses == null) {
            return null;
        }

        int low = 0;
        int high = buses.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (buses[mid].getBusId() == busId) {
                return buses[mid];
            }

            if (buses[mid].getBusId() < busId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }

    public static Route search(Route[] routes, int routeId) {

        if (routes == null) {
            return null;
        }

        int low = 0;
        int high = routes.length - 1;

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (routes[mid].getRouteId() == routeId) {
                return routes[mid];
            }

            if (routes[mid].getRouteId() < routeId) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        return null;
    }
}
