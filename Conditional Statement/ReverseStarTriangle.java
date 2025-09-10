// Write a Java program to generate the following * triangles.

import java.util.Scanner;

public class ReverseStarTriangle {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              for (int i = n; i >= 1; i--) {
                     for (int k = 1; k <= n - i; k++) {
                            System.out.print(" ");
                     }
                     for (int j = i; j >= 1; j--) {
                            System.out.print("*");
                     }
                     System.out.println();
              }
              in.close();
       }
}
