// Write a Java program to find the index of a value in a sorted array. If the value does not find return the index where it would be.

import java.util.Scanner;

public class InsertIndexInSortedArray {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              int[] sortedArray = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
              System.out.println("Enter the number to find: ");
              int num = in.nextInt();

              boolean bool = false;
              for (int i = 0; i <= sortedArray.length - 1; i++) {
                     if (sortedArray[i] == num) {
                            System.out.println("Index of " + num + " is " + i);
                            bool = true;
                            break;
                     }
              }
              if (bool == false) {
                     System.out.println("The searched number not found");
              }
              in.close();
       }
}
