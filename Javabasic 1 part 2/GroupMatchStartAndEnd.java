// Write a Java program to check if a group of numbers (l) at the start and end of a given array are the same.

import java.util.Arrays;

public class GroupMatchStartAndEnd {
       public static void main(String[] args) {

              // This code only compares correspondin first and last 2 numbers of array
              int[] array = { 10, 20, 30, 40, 50, 10, 20 };
              System.out.println("Original Array: " + Arrays.toString(array));

              int count = 0;
              int j = array.length - 2;

              for (int i = 0; i <= 1; i++) {
                     if (array[i] == array[j]) {
                            count++;
                            j++;
                     }
              }

              if (count >= 2) {
                     System.err.println("True");
              } else {
                     System.out.println("False");
              }
       }
}
