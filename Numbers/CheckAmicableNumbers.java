// Write a Java program to check two numbers are Amicable numbers or not.

// Amicable numbers: They are two different numbers so related that the sum of the proper divisors of each is equal to the other number.ex. 220(prop. divisor: 1, 2, 4, 5, 10, 11, 20, 22, 44, 55, and 110 Their sum = 284) and 284(1, 2, 4, 71, and 142 their sum = 220)

// The first ten amicable pairs are: (220, 284), (1184, 1210), (2620, 2924), (5020, 5564), (6232, 6368), (10744, 10856), (12285, 14595), (17296, 18416), (63020, 76084), and (66928, 66992).

import java.util.Scanner;

public class CheckAmicableNumbers {

       public static boolean isAmicable(int num1, int num2) {
              int n = (num1 > num2) ? num1 : num2;
              int sum1 = 0, sum2 = 0;
              for (int i = 1; i <= n / 2; i++) {
                     if (num1 % i == 0) {
                            sum1 += i;
                     }
                     if (num2 % i == 0) {
                            sum2 += i;
                     }
              }
              return ((num1 == sum2) && (num2 == sum1));
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter first number: ");
              int num1 = in.nextInt();
              System.out.print("Enter second number: ");
              int num2 = in.nextInt();

              System.out.println(" Is These numbers are amicable : " + isAmicable(num1, num2));
              in.close();
       }
}
