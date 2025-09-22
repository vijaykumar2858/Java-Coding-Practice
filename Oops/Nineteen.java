// 19. Write a Java program to create a class with methods to search for flights and hotels, and to book and cancel reservations.
// Code is pending so leave it: 

import java.time.LocalDate;
import java.util.ArrayList;

class TravelApp {
       private ArrayList<Flight> flights = new ArrayList<>();
       private ArrayList<Hotel> hotels = new ArrayList<>();

       public void addFlight(Flight flght) {
              flights.add(flght);
       }

       public void searchFlight(String destination, LocalDate date) {
              for (Flight flight : flights) {
                     if (destination.equals(flight.getDestination()) && date.equals(flight.getDate())) {
                            System.out.println("Flight is available");
                     } else {
                            System.out.println("Flight not found");
                     }
              }
       }

}

class Flight {
       private LocalDate date;
       private final String Source = "Mumbai";
       private String destination;

       public Flight(String destination, LocalDate date) {
              this.destination = destination;
              this.date = date;
       }

       public LocalDate getDate() {
              return date;
       }

       public String getDestination() {
              return destination;
       }

       public String getSource() {
              return Source;
       }

}

class Hotel {
       private String name;
       private String city;
       private LocalDate date;
       private int room;

       public Hotel(String name, String city, LocalDate date, int room) {
              this.name = name;
              this.city = city;
              this.date = date;
              this.room = room;
       }
}

public class Nineteen {
       public static void main(String[] args) {
              TravelApp travel = new TravelApp();
              Flight flight1 = new Flight("Goa", LocalDate.of(2025, 8, 17));
              Flight flight2 = new Flight("Kolkata", LocalDate.of(2025, 8, 18));
              Flight flight3 = new Flight("Pune", LocalDate.of(2025, 8, 19));
              travel.addFlight(flight1);
              travel.addFlight(flight2);
              travel.addFlight(flight3);
              travel.searchFlight("Goa", LocalDate.of(2025, 8, 17));
       }
}
