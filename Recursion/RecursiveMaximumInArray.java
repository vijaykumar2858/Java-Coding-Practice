package Recursion;

import java.util.Arrays;

// Write a Java recursive method to find the maximum element in an array.

public class RecursiveMaximumInArray {

       public static int maximum_element_array(int[] arr, int index, int max) {
              if (index == arr.length) {
                     return max; // base case
              }
              if (arr[index] > max) {
                     max = arr[index];
              }
              return maximum_element_array(arr, index + 1, max);
       }

       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 2, 55, 2, 7, 10, 122, 110 };

              System.out.println("Original Array: " + Arrays.toString(array));
              System.out.println(
                            "The maximum element in an array is "
                                          + maximum_element_array(array, 0, 0));
       }
}
