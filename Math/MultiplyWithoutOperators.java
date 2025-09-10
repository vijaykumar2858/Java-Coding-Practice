// Write a Java program to multiply two integers without multiplication, division, bitwise operators, and loops.
// Difficulty : Medium

import java.util.Scanner;

public class MultiplyWithoutOperators {

       public static int multiply(int a, int b) {
              if (a == 0 || b == 0) {
                     return 0;
              }
              if (b > 0) {
                     return a + multiply(a, b - 1);
              }
              if (b < 0) {
                     return -multiply(a, -b); // here -b makes -ve no. into +ve . eg b = -3 then -b = 3 
                     // and call fun and give result from b>0 condition.
              }
              return 1; // This line is redundant and will never be reached/Used because all possible cases for b (positive, negative, zero) are already handled.
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.print("Enter the second number: ");
              int num2 = in.nextInt();

              System.out.println("The multiply of two numbers are: " + multiply(num1, num2));
              in.close();
       }
}
