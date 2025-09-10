// Write a Java program to merge two given sorted arrays of integers and create another sorted array.

import java.util.Arrays;

public class MergeTwoSortedArrays {
       public static void main(String[] args) {
              int[] array1 = { 1, 2, 3, 4 };
              int[] array2 = { 2, 5, 7, 8 };
              int[] result = new int[array1.length + array2.length];
              int[] result2 = new int[array1.length + array2.length];

              // Merged two arrays without sorted
              int j = 0;
              for (int i = 1; i <= 2; i++) {
                     for (int k = 0; k < array1.length; k++) {
                            if (i == 1) {
                                   result[j++] = array1[k];
                            } else {
                                   result[j++] = array2[k];
                            }
                     }
              }

              System.out.println(Arrays.toString(result));

              int n = 0;
              int min = result[0];
              for (int l = 0; l < result.length - 2; l++) {
                     for (int m = l + 1; m < result.length - 1; m++) {
                            if (result[m] < min) {
                                   min = result[m];
                            }
                     }
                     result2[n++] = min;
              }
              System.out.println(Arrays.toString(result2));

       }
}
