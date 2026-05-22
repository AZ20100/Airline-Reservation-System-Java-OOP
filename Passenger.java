package java_project;

public class Passenger {
    private int passengerID;
    private String passengerName;
    private String flightNumber;

//    public Passenger(int passengerID, String flightNumber, int passengerName) {
//        this.passengerID = passengerID;
//        this.flightNumber = flightNumber;
//        this.passengerName = passengerName;
//    }

    public int getPassengerID() {
        return passengerID;
    }

    public void setPassengerID(int passengerID) {
        this.passengerID = passengerID;
    }

    public String getPassengerName() {
        return passengerName;
    }

    public void setPassengerName(String passengerName) {
        this.passengerName = passengerName;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {
        this.flightNumber = flightNumber;
    }
}
