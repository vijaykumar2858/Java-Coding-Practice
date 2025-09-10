// Write a Java program that accepts three integer values and returns true if one is 20 and the subtractions of other numbers is greater than 20.

import java.util.Scanner;

public class CheckSubtractionDifference {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = input.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = input.nextInt();
              System.out.println("Enter the third number: ");
              int num3 = input.nextInt();

              if (num1 == 20 && Math.abs(num2 - num3) >= 20) {
                     System.out.println("True");
              } else if (num2 == 20 && Math.abs(num1 - num3) >= 20) {
                     System.out.println("True");
              } else if (num3 == 20 && Math.abs(num1 - num2) >= 20) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
              input.close();
       }
}

//NOTES: Math.abs: returns the absolute value of an int value. If the argument is not negative, the argument is returned. If the argument is negative, the negation of the argument is returned.
