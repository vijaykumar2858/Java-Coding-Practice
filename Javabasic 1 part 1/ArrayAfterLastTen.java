// Write a Java program to create an array from a given array of integers. The newly created array will contain elements from the given array after the last element value is 10.

import java.util.Arrays;

public class ArrayAfterLastTen {
       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 5, 10, 9,  10, 30, 40, 50 };
              System.out.println("Original Array: " + Arrays.toString(array));

              // finding index value of last 10 & counting length for new array
              int index10 = 0;
              int i = array.length - 1;
              while (array[i] != 10) {
                     index10++;
                     --i;
              }

              // length for new array
              int[] result = new int[index10]; // new array with length

              // elements after 10 and assinging them into new array
              int k = 0;
              for (int j = i + 1; j <= array.length - 1; j++) {
                     result[k++] = array[j];
              }

              System.out.println("New Array: " + Arrays.toString(result));

       }
}
