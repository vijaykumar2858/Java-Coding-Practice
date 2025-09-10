// Write a Java program to get the first occurrence (Position starts from 0.) of an element of a given array.

import java.util.Scanner;

public class FirstOccurrenceInArray {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
              System.out.println("Enter the element to find: ");
              int num = in.nextInt();

              boolean bool = false;
              // Finding the first occurrence using loop
              for (int i = 0; i <= array.length-1; i++) {
                     if (array[i] == num) {
                            System.out.println("First occurrence of " + num + " at index " + i);
                            bool = true;
                            break;
                     }
              }
              if (bool == false) {
                     System.out.println("The element is not found");
              }

              in.close();
       }
}
