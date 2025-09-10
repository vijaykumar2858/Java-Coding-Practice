// Write a Java program to create an array from a given array of integers. The newly created array will contain the elements from the given array before the last element value of 10.

import java.util.Arrays;

public class ArrayBeforeLastTen {
       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 5, 10, 9, 10, 30, 40, 50 };
              System.out.println("Original Array: " + Arrays.toString(array));

              // finding index value of last 10 & counting length for new array
              int index10 = array.length - 1;
              while (array[index10] != 10) {
                     --index10; 
              }

              // length for new array
              int[] result = new int[index10]; // new array with length

              // elements before 10 and assinging them into new array
              int k = 0;
              for (int j = 0; j <= index10 - 1; j++) {
                     result[k++] = array[j];
              }

              System.out.println("New Array: " + Arrays.toString(result));

       }
}
