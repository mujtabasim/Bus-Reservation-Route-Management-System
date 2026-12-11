
package algorithms;

import models.Bus;

public class LinearSearch {

    public static Bus search(Bus[] buses, int busId) {

        if (buses == null) {
            return null;
        }

        for (int i = 0; i < buses.length; i++) {

            if (buses[i].getBusId() == busId) {
                return buses[i];
            }
        }

        return null;
    }
}
