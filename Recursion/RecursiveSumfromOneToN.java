package Recursion;

// Write a Java recursive method to calculate the sum of all numbers from 1 to n.

import java.util.Scanner;

public class RecursiveSumfromOneToN {

       public static int sum_of_n_numbers(int n) {
              if (n == 1) {
                     return 1;
              }
              return n + sum_of_n_numbers(n - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The sum is " + sum_of_n_numbers(num));
              in.close();
       }
}
