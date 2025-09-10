// Write a Java program to swap the first and last elements of an array (length must be at least 1) and create another array.

import java.util.Arrays;

public class SwapFirstAndLastElements {
       public static void main(String[] args) {
              int[] array = { 10, 20, 30, 40, 50, 90 };

              System.out.println("Original Array: " + Arrays.toString(array));

              int x = array[0];
              array[0] = array[array.length - 1];
              array[array.length - 1] = x;

              System.out.println("New array after swaping the first and last elements: " + Arrays.toString(array));

       }
}
