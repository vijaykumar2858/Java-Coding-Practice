// Write a Java method that accepts three integers and checks whether they are consecutive or not. Returns true or false.

import java.util.Scanner;

public class CheckConsecutiveIntegers {

       public static boolean check_consecutive(int x, int y, int z) {
              boolean bool = false;
              if ((y == x + 1) && (z == y + 1)) {
                     bool = true;
              }
              return bool;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the firts number: ");
              int num1 = in.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = in.nextInt();
              System.out.println("Enter the third number: ");
              int num3 = in.nextInt();

              System.out.println(check_consecutive(num1, num2, num3));

              in.close();
       }
}
