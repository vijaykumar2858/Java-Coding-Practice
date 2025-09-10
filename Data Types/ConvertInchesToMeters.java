// Write a Java program that reads a number in inches and converts it to meters.
// Note: One inch is 0.0254 meter. 

import java.util.Scanner;

public class ConvertInchesToMeters {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter a number for inch: ");
              double inch = in.nextFloat();
              double meters = (0.0254 * inch);

              System.out.println(inch + " inch is " + meters + " meters ");

              in.close();
       }
}
