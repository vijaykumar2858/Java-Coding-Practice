// Write a Java program to create an array of length 2 from two integer arrays with three elements. The newly created array will contain the first and last elements from the two arrays.

/* public class NewArrayWithEndsOfTwoArrays {
       public static void main(String[] args) {
              int[] array1 = { 10, 50, 30 };
              int[] array2 = { 20, -30, 40 };
              int[] result = new int[2];

              result[0] = array1[0];
              result[1] = array2[2];

              System.out.print("New Array : ");
              for (int i = 0; i <= 1; i++) {
                     System.out.print(result[i]+" ");
              }
       }
} */

// ***********************************************OR**********************************************************

import java.util.Arrays;

public class NewArrayWithEndsOfTwoArrays {
       public static void main(String[] args) {
              // Define two integer arrays (array1 and array2)
              int[] array1 = { 50, -20, 0 };
              int[] array2 = { 5, -50, 10 };

              // Print the elements of array1
              System.out.println("Array1: " + Arrays.toString(array1));

              // Print the elements of array2
              System.out.println("Array2: " + Arrays.toString(array2));

              // Create a new array, array_new, with elements from array1 and array2
              int[] array_new = { array1[0], array2[2] };

              // Print the elements of the new array, array_new
              System.out.println("New Array: " + Arrays.toString(array_new));
       }
}
