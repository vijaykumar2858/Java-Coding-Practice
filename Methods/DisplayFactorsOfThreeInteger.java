// Write a Java method to display the factors of 3 in a given integer.

import java.util.Scanner;

public class DisplayFactorsOfThreeInteger {

       public static void display_factors_three(int n) {
              System.out.println("Factors of 3 of the said integer: ");
              System.out.print(n + " = ");
              while (n % 3 == 0) {
                     System.out.print(3 + " * ");
                     n = n / 3;
              }
              System.out.print(n);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();

              display_factors_three(num);
              in.close();
       }
}
