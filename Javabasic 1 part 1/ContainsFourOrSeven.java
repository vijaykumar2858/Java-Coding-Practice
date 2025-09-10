// Write a Java program to test that a given array of integers of length 2 contains a 4 or a 7.

import java.util.Arrays;

public class ContainsFourOrSeven {
       public static void main(String[] args) {
              int[] array = { 4, 8 };

              System.out.println("Original Array: " + Arrays.toString(array));
              if (array[0] == 4 && array[1] == 7 || array[0] == 7 && array[1] == 4) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }

       }
}
