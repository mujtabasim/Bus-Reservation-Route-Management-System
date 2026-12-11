
package algorithms;
import models.Passenger;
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

    public static Passenger search(Passenger[] passengers, int passengerId) {

        if (passengers == null) {
            return null;
        }

        for (Passenger passenger : passengers) {

            if (passenger.getPassengerId() == passengerId) {
                return passenger;
            }
        }

        return null;
    }
}
