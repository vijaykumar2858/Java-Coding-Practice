// Write a Java program to make such a pattern like a pyramid with a number that repeats in the same row.

import java.util.Scanner;

public class PyramidWithRepeatingNumbers {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              for (int i = 1; i <= n; i++) {
                     for (int k = 1; k <= n - i; k++) {
                            System.out.print(" ");
                     }
                     for (int j = 1; j <= i; j++) {
                            System.out.print(i + " ");
                     }
                     System.out.println();
              }
              in.close();
       }
}
