package Recursion;

// Write a Java recursive method to find the greatest common divisor (GCD) of two numbers.
// ANSWER: Euclidean Algorithm (Efficient)

// GCD(a, b) = GCD(b, a % b)
// Base Case: If b == 0, then GCD(a, b) = a.

// Example: Find GCD(24, 36):
// GCD(36, 24) → 36 % 24 = 12
// GCD(24, 12) → 24 % 12 = 0
// GCD(12, 0) → Answer = 12

import java.util.Scanner;

public class RecursiveGCDOfTwoNumbers {

       public static int GCD_of_two_numbers(int a, int b) {
              if (b == 0) {
                     return a; // Base case: If b becomes 0, return a as the GCD
              }
              return GCD_of_two_numbers(b, a % b); // Recursive call with (b, remainder of a/b)
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.print("Enter the second number: ");
              int num2 = in.nextInt();

              System.out.println(
                            "The GCD of " + num1 + " and " + num2 + " is: " + GCD_of_two_numbers(num1, num2));
              in.close();
       }
}
