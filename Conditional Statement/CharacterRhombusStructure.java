// Write a Java program to display the following character rhombus structure.

import java.util.Scanner;

public class CharacterRhombusStructure {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the no. of rows: ");
              int n = in.nextInt();

              for (int i = 1; i <= n; i++) {
                     for (int j = 1; j <= n - i; j++) {
                            System.out.print(" ");
                     }
                     int x = 65;
                     for (int j = 1; j <= i; j++) {
                            System.out.print((char) x++);
                     }
                     x = x - 2;
                     for (int k = 2; k <= i; k++) {
                            System.out.print((char) x--);
                     }
                     System.out.println();
              }
              for (int i = 1; i <= n - 1; i++) {
                     for (int j = 1; j <= i; j++) {
                            System.out.print(" ");
                     }
                     int y = 65;
                     for (int k = 1; k <= n - i; k++) {
                            System.out.print((char) y++);
                     }
                     y = y - 2;
                     for (int l = 1; l <= n - i - 1; l++) {
                            System.out.print((char) y--);
                     }
                     System.out.println();
              }

              in.close();
       }
}
