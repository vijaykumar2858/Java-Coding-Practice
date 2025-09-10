// Write a Java program to check whether a number is a Pronic or not.
// Pronic Number: A pronic number is a number which is the product of two consecutive integers, that is, a number of the form n(n + 1). The first few pronic numbers are: 0, 2, 6, 12, 20, 30, 42, 56, 72, 90, 110, 132, 156, 182, 210, 240, 272, 306, 342, 380, 420, 462 … etc.

import java.util.Scanner;

public class CheckPronicNumber {

       public static boolean isPronic(int n) {
              if (n == 0) {
                     return true;
              }
              for (int i = 1; i < n; i++) {
                     if (i * (i + 1) == n) {
                            return true;
                     }
              }
              return false;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("The number is Pronic : " + isPronic(num));

              in.close();
       }
}
