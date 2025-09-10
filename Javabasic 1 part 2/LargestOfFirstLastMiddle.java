// Write a Java program to find the largest element between the first, last, and middle values in an array of integers (even length).

import java.util.Arrays;

public class LargestOfFirstLastMiddle {
       public static void main(String[] args) {
              int[] array = { 90, 20, 500, 40, 50, 67 };

              int max = 0;
              int middle = array[(array.length - 1) / 2];
              if (array[0] > middle && array[0] > array[array.length - 1]) {
                     max = array[0];
              } else if (middle > array[0] && middle > array[array.length - 1]) {
                     max = middle;
              } else {
                     max = array[array.length - 1];
              }

              System.out.println("Original Array: " + Arrays.toString(array));
              System.out.println("Largest element between first, last, and middle values: " + max);
       }
}
