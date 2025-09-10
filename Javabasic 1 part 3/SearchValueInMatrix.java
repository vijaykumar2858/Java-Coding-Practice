// Write a Java program that searches for a value in an m x n matrix.

import java.util.Scanner;

public class SearchValueInMatrix {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              int[][] array = { { 1, 2, 3 }, { 4, 5, 6 }, { 7, 8, 9 } };
              System.out.println("Enter the element to find: ");
              int num = in.nextInt();

              boolean bool = false;
              for (int i = 0; i <= 2; i++) {
                     for (int j = 0; j < array[i].length; j++) {
                            if (array[i][j] == num) {
                                   System.out.println("value " + num + " finds at " + (i + 1) + " row " + (j + 1)
                                                 + " column ");
                                   bool = true;
                                   break;
                            }
                     }
              }
              if (bool == false) {
                     System.out.println("The element is not found");
              }
              in.close();
       }
}
