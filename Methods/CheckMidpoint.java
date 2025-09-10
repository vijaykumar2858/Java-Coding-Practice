// Write a Java method that accepts three integers and returns true if one is the middle point between the other two integers, otherwise false.

import java.util.Scanner;

public class CheckMidpoint {

       public static boolean check_midpoint(int x, int y, int z) {
              if (x == ((y + z) / 2) || y == ((x + z) / 2) || z == ((x + y) / 2)) {
                     return true;
              } else {
                     return false;
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = in.nextInt();
              System.out.println("Enter the third number: ");
              int num3 = in.nextInt();

              System.out.println(
                            "Check whether the three said numbers has a midpoint!\n"
                                          + check_midpoint(num1, num2, num3));

              in.close();
       }
}
