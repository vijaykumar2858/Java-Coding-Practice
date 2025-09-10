// Write a Java program to get the largest value between the first and last elements of an array (length 3) of integers.

import java.util.Arrays;

public class LargestOfFirstOrLastElement {
       public static void main(String[] args) {
              int[] array = { 90, 40, 100 };

              // Using ternary operator 
              System.out.println("Original Array: " + Arrays.toString(array));
              System.out.print("Larger value between first and last element: ");
              int result = array[0] > array[array.length - 1] ? array[0] : array[array.length - 1];
              System.out.print(result);

       }
}
