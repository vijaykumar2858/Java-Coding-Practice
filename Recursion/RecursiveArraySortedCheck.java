package Recursion;

// Write a Java recursive method to check if a given array is sorted in ascending order.

import java.util.Arrays;

public class RecursiveArraySortedCheck {

       public static boolean is_sorted(int[] arr, int index, int max) {
              if (index == arr.length) {
                     return true;
              }
              if (arr[index] >= max) {
                     max = arr[index];
                     return is_sorted(arr, index + 1, max);
              }
              return false;
       }

       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 10, 50, 99, 110 };

              System.out.println("Original Array: " + Arrays.toString(array));
              System.out.println("Is array sorted in ascending order?: " + is_sorted(array, 0, 0));
       }
}
