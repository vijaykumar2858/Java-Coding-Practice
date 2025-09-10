package Recursion;

// Write a Java recursive method to find the sum of the digits of a given integer.

import java.util.Scanner;

public class RecursiveSumOfDigitsInInteger {

       public static int sum_of_digits(int num) {
              if (num == 0) {
                     return 0; // base case
              }
              return num % 10 + sum_of_digits(num / 10);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The sum of digits of number " + num + " is " + sum_of_digits(num));
              in.close();
       }
}
