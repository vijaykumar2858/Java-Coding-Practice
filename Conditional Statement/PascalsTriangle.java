// Write a Java program to display Pascal's triangle.
// Difficullty : Medium

import java.util.Scanner;

public class PascalsTriangle {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              for (int i = 0; i < n; i++) {
                     // Print spaces for formatting
                     for (int j = 0; j < n - i - 1; j++) {
                            System.out.print(" ");
                     }

                     int num = 1; // First element is always 1
                     for (int k = 0; k <= i; k++) {
                            if (k > 0) {
                                   num = num * (i - k + 1) / k; // Using nCr formula iteratively
                            }

                            System.out.print(num + " ");
                     }
                     System.out.println();
              }

              in.close();
       }
}
