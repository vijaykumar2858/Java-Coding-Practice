// Write a Java program to solve quadratic equations (use if, else if and else).

import java.util.Scanner;

public class SolveQuadraticEquation {

       public static void find_quadratic_roots(int a, int b, int c) {
              double discriminant = (b * b) - (4 * a * c);

              if (discriminant > 0) { // Two distinct real roots
                     double root = Math.sqrt(discriminant);
                     double root1 = (-b + root) / (2 * a);
                     double root2 = (-b - root) / (2 * a);
                     System.out.println("The roots are " + root1 + " and " + root2);
              } else if (discriminant == 0) { // One real root (both roots are equal)
                     double root = -b / (2.0 * a);
                     System.out.println("The root is " + root);
              } else { // No real roots (complex roots)
                     System.out.println("The equation has no real roots.");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a: ");
              int a = in.nextInt();
              System.out.print("Enter b: ");
              int b = in.nextInt();
              System.out.print("Enter c: ");
              int c = in.nextInt();

              if (a == 0) {
                     System.out.println("Enter the value of 'a' greater than 0");
              } else {
                     find_quadratic_roots(a, b, c);
              }

              in.close();
       }
}
