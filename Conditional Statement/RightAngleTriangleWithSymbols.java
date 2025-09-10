// Write a Java program to generate the following @'s triangle.

import java.util.Scanner;

public class RightAngleTriangleWithSymbols {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              for (int i = 1; i <= n; i++) {
                     for (int k = 1; k <= n - i; k++) {
                            System.out.print(" ");
                     }
                     for (int j = 1; j <= i; j++) {
                            System.out.print("@");
                     }
                     System.out.println();
              }
              in.close();
       }
}
