// Write a Java program to compute the result from the innermost brackets.
// Given Eqn: -19+ 7x- 4x2 + 6x3 

import java.util.Scanner;

public class EvaluatePolynomialEfficiently {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the value of x: ");
              int x = in.nextInt();

              float result = -19 + (7 * x) - (4 * x * x) + (6 * x * x * x);
              System.out.println("The result is " + result);
              in.close();
       }
}
