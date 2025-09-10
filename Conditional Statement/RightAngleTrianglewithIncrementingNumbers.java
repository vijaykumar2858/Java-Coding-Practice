// Write a Java program to make such a pattern like a right angle triangle with the number increased by 1.

import java.util.Scanner;

public class RightAngleTrianglewithIncrementingNumbers {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the no. of rows: ");
              int n = in.nextInt();

              int m = 1;
              for (int i = 1; i <= n; i++) {
                     for (int j = 1; j <= i; j++) {
                            System.out.print(m++ + " ");
                     }
                     System.out.println("\n");
              }
              in.close();
       }
}
