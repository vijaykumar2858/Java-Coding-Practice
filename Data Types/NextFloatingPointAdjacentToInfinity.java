// Write a Java program to get the next floating-point adjacent to positive and negative infinity from a given floating/double number.

// NOTE: (1) Math.nextUp(double): to find the next adjacent floating-point values in the direction of positive infinity (2) Math.nextDown(double): to find the next adjacent floating-point values in the direction of negative  infinity

import java.util.Scanner;

public class NextFloatingPointAdjacentToInfinity {
       public static void main(String[] args) {
              Scanner scanner = new Scanner(System.in);

              // Taking user input
              System.out.print("Enter a floating-point number: ");
              double num = scanner.nextDouble();

              // Finding next floating-point values towards positive and negative infinity
              double nextUp = Math.nextUp(num);
              double nextDown = Math.nextDown(num);

              // Printing the results
              System.out.println("Next floating-point towards positive infinity: " + nextUp);
              System.out.println("Next floating-point towards negative infinity: " + nextDown);

              // Checking for special cases of infinity
              System.out.println(
                            "Next floating-point after POSITIVE_INFINITY: " + Math.nextUp(Double.POSITIVE_INFINITY));
              System.out.println(
                            "Next floating-point before NEGATIVE_INFINITY: " + Math.nextDown(Double.NEGATIVE_INFINITY));

              scanner.close();
       }
}
