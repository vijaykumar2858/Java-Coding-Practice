// Write a Java program to multiply the corresponding elements of two integer arrays.

import java.util.Arrays;

public class MultiplyArrayElements {
       public static void main(String[] args) {
              int[] array1 = { 1, 2, 3, 4, 5 };
              int[] array2 = { 1, 2, 3, 4, 5 };
              int[] result = new int[array1.length];

              for (int i = 0; i <= array1.length - 1; i++) {
                     result[i] = array1[i] * array2[i];
              }

              System.out.println("Array 1: " + Arrays.toString(array1));
              System.out.println("Array 2: " + Arrays.toString(array2));
              System.out.println("Result: " + Arrays.toString(result));
       }
}
