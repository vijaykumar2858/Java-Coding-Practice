// Write a Java program that defines an enum called "Months" with constants representing the months of the year.

public class Months {
       public enum Month {
              JANUARY,
              FEBRUARY,
              MARCH,
              APRIL,
              MAY,
              JUNE,
              JULY,
              AUGUST,
              SEPTEMBER,
              OCTOBER,
              NOVEMBER,
              DECEMBER
       }

       public static void main(String[] args) {
              Month currentMonth = Month.MAY;
              System.out.println("Current month: " + currentMonth);
       }
}
