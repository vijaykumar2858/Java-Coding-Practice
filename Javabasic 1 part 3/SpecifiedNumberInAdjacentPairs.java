// Write a Java program that checks if a specified number appears in every pair of adjacent integers of a given array of integers.

import java.util.Scanner;

public class SpecifiedNumberInAdjacentPairs {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the specific number: ");
              int num = input.nextInt();
              int[] array = { 10, 20, 30, 20, 40, 20, 50, 20, 60, 20, 70, 20, 80 };

              int count = 0;
              for (int i = 0; i <= array.length - 2; i++) {
                     if (array[i] == num || array[i + 1] == num) {
                            count++;
                     }
              }
              if (count == array.length - 1) { // no. of adjacent pairs = array length-1;
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }

              input.close();
       }
}
