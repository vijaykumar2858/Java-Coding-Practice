package Recursion;

// Write a Java recursive method to calculate the factorial of a given positive integer.

import java.util.Scanner;

public class RecursiveFactorialCalculation {

       public static int calculate_factorial(int n) {
              if (n == 1) { // base case : where recusive function stops
                     return 1;
              }
              return n * calculate_factorial(n - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The factorial of " + num + " is " + calculate_factorial(num));
              in.close();
       }
}
