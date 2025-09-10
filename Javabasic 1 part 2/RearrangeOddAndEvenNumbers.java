// Write a Java program to rearrange all the elements of a given array of integers so that all the odd numbers come before all the even numbers.

import java.util.Arrays;

public class RearrangeOddAndEvenNumbers {
       public static void main(String[] args) {
              int[] array = { 10, 20, 30, 40, 50, 67, 77, 89, 97, 101 };
              int[] result = new int[array.length];
              int index = 0;

              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] % 2 != 0) {
                            result[index++] = array[i];
                     }
              }
              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] % 2 == 0) {
                            result[index++] = array[i];
                     }
              }
              System.out.println("The original Array is: " + Arrays.toString(array));
              System.out.println("The result Array is: " + Arrays.toString(result));
       }
}
