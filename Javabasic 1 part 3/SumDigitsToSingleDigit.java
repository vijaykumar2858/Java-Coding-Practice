// Write a Java program to add all the digits of a given positive integer until the result has a single digit.

import java.util.Scanner;

public class SumDigitsToSingleDigit {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = input.nextInt();

              int sum = 0;
              while (num != 0) {
                     sum = sum + num % 10;
                     num = num / 10;
              }
              System.out.println(sum);

              int sum2 = 0;
              while (sum != 0 || sum2 >= 10) {
                     sum2 = sum2 + sum % 10;
                     sum = sum / 10;
              }
              System.out.println(sum2);
              input.close();
       }
}
