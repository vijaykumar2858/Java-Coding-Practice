// 12. Write a Java program to create a class called "Airplane" with a flight number, destination, and departure time attributes, and methods to check flight status and delay

import java.time.LocalTime;

class Airplane {
       private String flightNumber;
       private String destination;
       private LocalTime departureTime;
       private int delayTime;

       public Airplane(String flightNumber, String destination, LocalTime departureTime) {
              this.flightNumber = flightNumber;
              this.destination = destination;
              this.departureTime = departureTime;
              this.delayTime = 0;
       }

       public String getFlightNumber() {
              return flightNumber;
       }

       public void setFlightNumber(String flightNumber) {
              this.flightNumber = flightNumber;
       }

       public String getDestination() {
              return destination;
       }

       public void setDestination(String destination) {
              this.destination = destination;
       }

       public LocalTime getDepartureTime() {
              return departureTime;
       }

       public void setDepartureTime(LocalTime departureTime) {
              this.departureTime = departureTime;
       }

       public int getDelayTime() {
              return delayTime;
       }

       public void delayTime(int minutes) {
              this.delayTime = minutes;
              this.departureTime = departureTime.plusMinutes(minutes);
       }

       public void checkStatus() {
              if (delayTime == 0) {
                     System.out.println("The flight " + flightNumber + " is on time.");
              } else {
                     System.out.println("The flght " + flightNumber + " is delayed by " + delayTime + " minutes");
              }
       }
}

public class Twelth {
       public static void main(String[] args) {
              Airplane flight1 = new Airplane("ABC123", "Newzeland", LocalTime.of(10, 0));
              Airplane flight2 = new Airplane("PQR456", "Newyork", LocalTime.of(10, 30));
              Airplane flight3 = new Airplane("XYZ780", "Singapore", LocalTime.of(11, 0));

              System.out.println("Flight status: ");
              flight1.checkStatus();
              flight2.checkStatus();
              flight3.checkStatus();
              System.out.println();

              flight1.delayTime(40);
              flight2.delayTime(70);
              System.out.println("Current Flight status: ");
              flight1.checkStatus();
              flight2.checkStatus();
              flight3.checkStatus();
       }
}
