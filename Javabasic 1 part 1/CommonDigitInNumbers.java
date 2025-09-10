// Write a Java program that accepts two integer values between 25 and 75 and returns true if there is a common digit in both numbers.

import java.util.Scanner;

public class CommonDigitInNumbers {

       public static void commonDigitInNumbers(int num1, int num2) {
              int x = 0;
              int y = 0;
              for (int i = 1; i <= 2; i++) {
                     x = num1 % 10;
                     y = num2 % 10;
                     num1 = num1 / 10;
                     num2 = num2 / 10;
                     if (x == y || num1 == y || num2 == x) {
                            System.out.println("True");
                            break;
                     }
              }
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = input.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = input.nextInt();

              commonDigitInNumbers(num1, num2);

              input.close();
       }
}
