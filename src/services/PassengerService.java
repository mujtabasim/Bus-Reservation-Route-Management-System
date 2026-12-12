
package services;

import models.Passenger;
import algorithms.LinearSearch;

public class PassengerService {

    private Passenger[] passengers;
    private int passengerCount;

    public PassengerService() {
        passengers = new Passenger[100];
        passengerCount = 0;
    }

    public boolean addPassenger(Passenger passenger) {

        if (passenger == null || passengerCount == passengers.length) {
            return false;
        }

        for (int i = 0; i < passengerCount; i++) {
            if (passengers[i].getPassengerId() == passenger.getPassengerId()) {
                return false;
            }
        }

        passengers[passengerCount] = passenger;
        passengerCount++;

        return true;
    }

    public void displayPassengers() {

        if (passengerCount == 0) {
            System.out.println("No passengers registered!");
            return;
        }

        System.out.println("\n===== PASSENGER RECORDS =====");

        for (int i = 0; i < passengerCount; i++) {
            System.out.println(passengers[i]);
            System.out.println("--------------------");
        }
    }

    public Passenger searchPassenger(int passengerId) {

        Passenger passenger = LinearSearch.search(
                getAllPassengers(),
                passengerId
        );

        if (passenger != null) {
            System.out.println("Passenger Found!");
            System.out.println(passenger);
        } else {
            System.out.println("Passenger Not Found!");
        }

        return passenger;
    }

    public boolean updatePassenger(int passengerId, String name,
                                   String phoneNumber, String email) {

        Passenger passenger = searchPassenger(passengerId);

        if (passenger == null) {
            return false;
        }

        passenger.setName(name);
        passenger.setPhoneNumber(phoneNumber);
        passenger.setEmail(email);

        return true;
    }

    public boolean deletePassenger(int passengerId) {

        int index = -1;

        for (int i = 0; i < passengerCount; i++) {

            if (passengers[i].getPassengerId() == passengerId) {
                index = i;
                break;
            }
        }

        if (index == -1) {
            return false;
        }

        for (int i = index; i < passengerCount - 1; i++) {
            passengers[i] = passengers[i + 1];
        }

        passengers[passengerCount - 1] = null;
        passengerCount--;

        return true;
    }

    public Passenger[] getAllPassengers() {

        Passenger[] activePassengers = new Passenger[passengerCount];

        for (int i = 0; i < passengerCount; i++) {
            activePassengers[i] = passengers[i];
        }

        return activePassengers;
    }

    public int getPassengerCount() {
        return passengerCount;
    }

    public Passenger findPassenger(int passengerId) {
        return LinearSearch.search(getAllPassengers(), passengerId);
    }
}
