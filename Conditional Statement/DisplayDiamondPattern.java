// Write a Java program to display the pattern like a diamond.

import java.util.Scanner;

public class DisplayDiamondPattern {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              int m = (n + 1) / 2;
              // Upper Diamond
              for (int i = 1; i <= m; i++) {
                     for (int j = 1; j <= m - i; j++) { // print spaces
                            System.out.print(" ");
                     }
                     for (int k = 1; k <= ((i * 2) - 1); k++) { // print *
                            System.out.print("*");
                     }
                     System.out.println();
              }

              // Lower Diamond
              for (int i = m - 1; i >= 1; i--) {
                     for (int j = 1; j <= m - i; j++) { // print spaces
                            System.out.print(" ");
                     }
                     for (int k = 1; k <= ((i * 2) - 1); k++) { // print *
                            System.out.print("*");
                     }
                     System.out.println();
              }

              in.close();
       }
}
