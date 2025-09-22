// 28. Write a Java program to create a class called "Reservation" with attributes for reservation ID, customer name, and date. Create subclasses "ResortReservation" and "RailwayReservation" that add specific attributes like room number for hotels and seat number for flights. Implement methods to check reservation status and modify reservation details.

import java.time.LocalDate;

class Reservation {
       private String reservationId;
       private String name;
       private LocalDate date;

       public Reservation(String reservationId, String name, LocalDate date) {
              this.date = date;
              this.name = name;
              this.reservationId = reservationId;
       }

       public String getReservationId() {
              return reservationId;
       }

       public String getName() {
              return name;
       }

       public LocalDate getDate() {
              return date;
       }

       public void checkReservation() {
              System.out.println("Reservation Id: " + reservationId);
              System.out.println("Customer name: " + name);
              System.out.println("Reservation date: " + date);
              System.out.println("Status: Confirmed");
       }

       public void modifyReservation(String resevationId, LocalDate date) {
              this.reservationId = resevationId;
              this.date = date;
              System.out.println("Reservation Modified successfully.");
       }

}

class ResortReservation extends Reservation {
       private int roomNumber;

       ResortReservation(String reservationId, String name, LocalDate date, int roomNumber) {
              super(reservationId, name, date);
              this.roomNumber = roomNumber;
       }

       public int getRoomNumbers() {
              return roomNumber;
       }

       public void checkReservation() {
              super.checkReservation();
              System.out.println("Room number: " + roomNumber);
       }

       public void modifyReservation(String resevationId, LocalDate date, int roomNumber) {
              super.modifyReservation(getReservationId(), getDate());
              this.roomNumber = roomNumber;
              System.out.println("Room number updated succescfully.");
       }

}

class RailwayReservation extends Reservation {
       private int seatNumber;

       public RailwayReservation(String reservationId, String name, LocalDate date, int seatNumber) {
              super(reservationId, name, date);
              this.seatNumber = seatNumber;
       }

       public int getSeatNumbers() {
              return seatNumber;
       }

       public void checkReservation() {
              super.checkReservation();
              System.out.println("Seat number: " + seatNumber);
       }

       public void modifyReservation(String resevationId, LocalDate date, int seatNumber) {
              super.modifyReservation(getReservationId(), getDate());
              this.seatNumber = seatNumber;
              System.out.println("Seat number updated succescfully.");
       }
}

public class TwentyEight {
       public static void main(String[] args) {
              // Resort Reservation
              ResortReservation resortReservation = new ResortReservation("ABC123", "Vijay", LocalDate.now(), 377);

              resortReservation.checkReservation();
              System.out.println();

              resortReservation.modifyReservation("ABC123", LocalDate.now(), 380);
              resortReservation.checkReservation();
              System.out.println();

              // Railway Reservation
              RailwayReservation railwayReservation = new RailwayReservation("XYZ789", "Nitish", LocalDate.now(), 259);
              railwayReservation.checkReservation();
              System.out.println();

              railwayReservation.modifyReservation("XYZ789", LocalDate.now(), 260);
              railwayReservation.checkReservation();
              System.out.println();
       }
}
