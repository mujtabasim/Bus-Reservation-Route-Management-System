
package models;

public class Passenger {

    private int passengerId;
    private String name;
    private String phoneNumber;
    private String email;

    public Passenger(int passengerId, String name, String phoneNumber, String email) {
        this.passengerId = passengerId;
        this.name = name;
        this.phoneNumber = phoneNumber;
        this.email = email;
    }

    public int getPassengerId() {
        return passengerId;
    }

    public String getName() {
        return name;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public String getEmail() {
        return email;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    @Override
    public String toString() {
        return "Passenger ID: " + passengerId +
                "\nName: " + name +
                "\nPhone: " + phoneNumber +
                "\nEmail: " + email;
    }
}
