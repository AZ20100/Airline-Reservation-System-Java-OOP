package java_project;

import java_project.constants.Text;
import java_project.thems.Color;
import java_project.thems.Print;
import java_project.thems.Println;

import java.io.Serializable;

public class Flight  {
    static private int index = 0;
     private String flightNumber;
    private String departure;
    private String destination;
    private  String departureTime;
    private String arrivalTime;
    private int availableSeats;
public  Flight() {

}

    @Override
    public String toString() {

         index ++;
        return "\n" + Color.BLUE +index +". " + Color.RESET +
                flightNumber + " - " +
                departure + Color.RED + " to " + Color.RESET  +
                destination + " - " +
                 departureTime + Color.RED + " to " + Color.RESET  +
                  arrivalTime + " - " +
                Color.BLUE + availableSeats + Color.RESET + " Seats Available  ";
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public void setFlightNumber(String flightNumber) {

            this.flightNumber = flightNumber;
    }

    public String getDeparture() {
        return departure;
    }

    public void setDeparture(String departure) {
        this.departure = departure;
    }

    public String getDestination() {
        return destination;
    }

    public void setDestination(String destination) {
        this.destination = destination;
    }

    public String getDepartureTime() {
        return departureTime;
    }

    public void setDepartureTime(String departureTime) {
        this.departureTime = departureTime;
    }

    public String getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(String arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    public int getAvailableSeats() {
        return availableSeats;
    }

    public void setAvailableSeats(int availableSeats) {
        this.availableSeats = availableSeats;
    }
    public void decreaseAvailableSeats() {
         availableSeats--;
    }
    public void increaseAvailableSeats() {
        availableSeats++;
    }




}
