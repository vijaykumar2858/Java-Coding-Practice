// Write a Java program to rotate an array (length 3) of integers in the left direction.

import java.util.Arrays;

public class RotateArrayLeft {
       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 4, 5, 6 };
              System.out.println("Original Array: " + Arrays.toString(array));

              int[] result = new int[array.length];

              for (int i = 0; i <= array.length - 1; i++) {
                     if (i == array.length - 1) {
                            result[i] = array[0];
                     } else {
                            result[i] = array[i + 1];
                     }
              }
              System.out.println("New array : " + Arrays.toString(result));
       }
}
