// Write a Java method to display the current date and time.

public class DisplayCurrentDateAndTime {

       public static void display_date_time() {
              // Display the current date and time using System.currentTimeMillis()
              System.out.format("\nCurrent Date time: %tc%n\n", System.currentTimeMillis());
       }

       public static void main(String[] args) {
              display_date_time();
       }
}
