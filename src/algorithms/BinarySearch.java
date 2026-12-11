
package algorithms;

import models.Bus;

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
}
