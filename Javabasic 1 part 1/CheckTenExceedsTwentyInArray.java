// Write a Java program to determine whether the counts of number 10 in a given array of integers exceeds counts of 20.

import java.util.Arrays;

public class CheckTenExceedsTwentyInArray {
       public static void main(String[] args) {
              int[] array = { 5, 9, 10, 10, 20, 30, 40, 50, 60 };
              int count10 = 0;
              int count20 = 0;
              System.out.println("Array: " + Arrays.toString(array));

              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] == 10) {
                            count10++;
                     }
                     if (array[i] == 20) {
                            count20++;
                     }
              }
              if (count10 > count20) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
       }
}
