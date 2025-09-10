// Write a Java method for extracting the first digit from a positive or negative integer.

import java.util.Scanner;

public class ExtractFirstDigitOfInteger {

       public static int find_first_digit(int n) {
              while (n > 9) {
                     n = n / 10;
              }
              return n;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The first digit is: " + find_first_digit((int) Math.abs(num)));
              in.close();
       }
}
