// Write a Java program to count the elements that differ by 1 or less, between two given arrays of integers with the same length.

import java.util.Arrays;

public class CountElementsDifferByOne {
       public static void main(String[] args) {
              int[] array1 = { 10, 11, 10, 20, 43, 20, 50 };
              int[] array2 = { 10, 13, 11, 20, 44, 30, 50 };
              System.out.println("Array1: " + Arrays.toString(array1));
              System.out.println("Array2: " + Arrays.toString(array2));

              int count = 0;
              for (int i = 0; i <= array1.length - 1; i++) {
                     int diff = Math.abs(array1[i] - array2[i]);
                     if (diff == 0 || diff == 1) {
                            count++;
                     }
              }
              System.out.println("The no. of elements are: " + count);
       }
}
