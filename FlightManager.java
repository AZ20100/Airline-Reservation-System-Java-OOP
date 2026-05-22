package java_project;
import java_project.constants.Text;
import java_project.thems.Print;
import java_project.thems.Println;
import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;
import static java_project.constants.Text.*;



public class FlightManager {
    private final ArrayList<Flight> flights;
    private final ArrayList<Passenger> passengers;
//    static FileReader fr=null;
//    static FileWriter fw=null;
//    static BufferedWriter bw= null ;
//    static BufferedReader br=null;

    public FlightManager() {
        flights = new ArrayList<>();
        passengers=new ArrayList<>();
    }


    public void addFlight() throws IOException {
//        fw=new FileWriter(filePath ,true);
//        bw=new BufferedWriter(fw);

        Scanner sc = new Scanner(System.in);
        Print.purpleText(enterFlightNumber);
        String flightNumber = sc.nextLine();

        Print.purpleText(enterDeparture);
        String departure = sc.nextLine();

        Print.purpleText(enterDestination);
        String destination = sc.nextLine();

        Print.purpleText(enterDepartureTime);
        String departureTime = sc.nextLine();

        Print.purpleText(enterArrivalTime);
        String arrivalTime = sc.nextLine();

        Print.purpleText(enterAvailableSeats);
        int seats = sc.nextInt();

        Flight flight = new Flight();
        flight.setFlightNumber(flightNumber);
        flight.setDeparture(departure);
        flight.setDestination(destination);
        flight.setDepartureTime(departureTime);
        flight.setArrivalTime(arrivalTime);
        flight.setAvailableSeats(seats);

        flights.add(flight);
//        fw.write(String.valueOf(flights));
        Println.greenText(FlightAddedSuccessfully);

//bw.close();
//fw.close();
    }



    public void cancelReservation()
    {
        Scanner sc = new Scanner(System.in);
        Print.purpleText(enterPassengerID);
        int passengerID = sc.nextInt();
        for (int i = 0; i < passengers.size();i++)
        {
            if (passengers.get(i).getPassengerID() == passengerID){
                passengers.remove(i);
                flights.get(i).increaseAvailableSeats();
                Println.greenText(reservationCancelledSuccessfully);
            }


        }

    }



    public void bookSeat(){
        Scanner sc = new Scanner(System.in);
        Println.blueText(bookingSeat);
        Print.purpleText(enterFlightNumber);
        String flightNumber = sc.nextLine();
        Print.purpleText(enterPassengerName);
        String  passengerName = sc.nextLine();
        Print.purpleText(enterPassengerID);
        int  passengerID = sc.nextInt();
        for (int i=0 ; i < flights.size() ;i++){
            if (flightNumber.equals(flights.get(i).getFlightNumber()))
            {
                Passenger p = new Passenger();
                p.setFlightNumber(flightNumber);
                p.setPassengerID(passengerID);
                p.setPassengerName(passengerName);
                passengers.add(p);
                flights.get(i).decreaseAvailableSeats();
             Println.greenText(seatBookedSuccessfully);

            }
            else {
                Println.redText(flightNotFound);
            }
        }

    }


    public void viewFlights() throws IOException{
//        fr=new FileReader(filePath);
//        br=new BufferedReader(fr);
        System.out.println(flights);
//        String line="";
//        while((line =br.readLine())!=null){
//            Println.greenText(line);
//
//        }
//            br.close();
//            fr.close();

    }
    }




