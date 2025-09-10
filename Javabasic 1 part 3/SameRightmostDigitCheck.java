// Write a Java program that accepts three integers from the user and returns true if two or more of them (integers) have the same rightmost digit. The integers are non-negative.

import java.util.Scanner;

public class SameRightmostDigitCheck {

       public static boolean sameRightmostDigit(int x, int y, int z) {
              return ((x % 10) == (y % 10) || (y % 10 == z % 10) || (x % 10 == z % 10));
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input the first number: ");
              int num1 = input.nextInt();
              System.out.println("Input the second number: ");
              int num2 = input.nextInt();
              System.out.println("Input the third number: ");
              int num3 = input.nextInt();

              System.out.println("The result is: " + sameRightmostDigit(num1, num2, num3));

              input.close();
       }
}
