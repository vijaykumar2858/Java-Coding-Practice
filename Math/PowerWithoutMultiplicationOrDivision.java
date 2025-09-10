// Write a Java program to calculate power of a number without using multiplication(*) and division(/) operators.
// Difficulty : Medium

import java.util.Scanner;

public class PowerWithoutMultiplicationOrDivision {

       public static int power(int b, int p) {
              if (p == 0) {
                     return 1; // base case
              }
              int temp = b;
              int sum = b;
              for (int i = 1; i < p; i++) {
                     for (int j = 1; j < b; j++) {
                            sum += temp;
                     }
                     temp = sum;
              }
              return sum;

       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the base: ");
              int base = in.nextInt();
              System.out.print("Enter the power: ");
              int power = in.nextInt();

              System.out.println(base + " raised to " + power + " is " + power(base, power));
              in.close();
       }
}
