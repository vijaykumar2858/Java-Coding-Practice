// Write a Java program to find the square root of a number using the Babylonian method.

// ANSWER: Babylonian Square Root Method (Heron's Method): (X)n + 1 = 1/2 ( (X)n + S/(X)n )
// Where : S is the number whose square root is being calculated.
//        (X)n is the current approximation.
//        (X)n+1 is the next approximation.

import java.util.Scanner;

// Solution 1: 

/* public class BabylonianSquareRoot {

       public static float square_Root(double num) {
              double current_num = num / 2;
              double next_num = 0;
              double diff = 0.1;
              while (diff >= 0.000001) {
                     next_num = 0.5 * (current_num + (num / current_num));
                     diff = Math.abs(next_num - current_num);
                     current_num = next_num;
              }
              return (float)next_num;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Square root of a number using Babylonian method: " + square_Root(num));
              in.close();
       }
} */

// Solution 2: 

public class BabylonianSquareRoot {
       public static float square_Root(float num) {
              float a = num;
              float b = 1;
              double e = 0.000001;
              while (a - b > e) {
                     a = (a + b) / 2;
                     b = num / a;
              }
              return a;
       }

       public static void main(String[] args) {
              Scanner scan = new Scanner(System.in);
              System.out.print("Input an integer: ");
              int num = scan.nextInt();
              scan.close();
              System.out.println("Square root of a number using Babylonian method: " + square_Root(num));
       }

}