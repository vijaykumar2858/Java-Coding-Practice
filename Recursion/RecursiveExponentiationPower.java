package Recursion;

// Write a Java recursive method to calculate the exponentiation of a number (base) raised to a power (exponent).

import java.util.Scanner;

public class RecursiveExponentiationPower {

       public static int cal_power(int b, int p) {
              if (p == 1) {
                     return b; // base case
              }
              return b * cal_power(b, p - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the base: ");
              int base = in.nextInt();
              System.out.print("Enter the power: ");
              int power = in.nextInt();

              System.out.println(base + " raised to " + power + " is: " + cal_power(base, power));
              in.close();
       }
}
