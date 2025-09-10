// Write a Java program to print Floyd's Triangle.

import java.util.Scanner;

public class PrintFloydsTriangle {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              int m = 1;
              for (int i = 1; i <= n; i++) {
                     for (int j = 1; j <= i; j++) {
                            System.out.print(m++ + " ");
                     }
                     System.out.println();
              }
              in.close();
       }
}
