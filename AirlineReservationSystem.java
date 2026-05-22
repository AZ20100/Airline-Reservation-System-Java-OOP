package java_project;

import java_project.constants.Text;
import java_project.thems.Print;
import java_project.thems.Println;

import java.io.IOException;
import java.util.Scanner;

import static java_project.constants.Text.*;

public class AirlineReservationSystem {
    static  int flag=0;
    static void main() {
        FlightManager flightManager = new FlightManager();

while (flag !=1) {
Println.blueText(Text.welcomeMassage);
Print.blueText(Text.choice1);
Println.cyanText(addFlightText);
Print.blueText(Text.choice2);
Println.cyanText(Text.viewFlights);
Print.blueText(Text.choice3);
Println.cyanText(Text.bookSeat);
Print.blueText(Text.choice4);
Println.cyanText(Text.cancelReservation);
Print.blueText(Text.choice5);
Println.redText(Text.exit);

Print.purpleText(Text.enterChoice);
Scanner input = new Scanner(System.in);
int choice = input.nextInt();



switch (choice) {
    case 1:
        try {
            flightManager.addFlight();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        break;

        case 2:
            try {
                flightManager.viewFlights();
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
            break;


case 3: flightManager.bookSeat();
break;

case 4: flightManager.cancelReservation();
break;

    case 5 :
      flag=1;
      Println.greenText(exitSuccessfully);
      break;

    default:
        Println.redText(invalidChoice);

}




    }
    }
}
