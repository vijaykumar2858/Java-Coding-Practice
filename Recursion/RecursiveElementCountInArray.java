package Recursion;

// Write a Java recursive method to count the number of occurrences of a specific element in an array.
// Difficulty : Medium

import java.util.Scanner;

public class RecursiveElementCountInArray {

       public static int recursiveElementCountInArray(int[] arr, int target, int index) {
              if (index == arr.length) {
                     return 0; // base case
              }
              if (arr[index] == target) {
                     return 1 + recursiveElementCountInArray(arr, target, index + 1);
              }
              return 0 + recursiveElementCountInArray(arr, target, index + 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number to count: ");
              int target = in.nextInt();
              int[] array = { 1, 2, 3, 2, 10, 2, 7, 10, 2, 10 };

              System.out.println(
                            "The number of occurences of " + target + " is "
                                          + recursiveElementCountInArray(array, target, 0));
              in.close();
       }
}
