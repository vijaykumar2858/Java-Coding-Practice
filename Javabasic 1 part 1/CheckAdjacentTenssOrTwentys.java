// Write a Java program to test if an array of integers contains an element 10 next to 10 or an element 20 next to 20, but not both.

import java.util.Arrays;

public class CheckAdjacentTenssOrTwentys {
       public static void main(String[] args) {
              int[] array = { 10, 10, 30, 40, 50, 60, 70, 80, 90, 100 };
              System.out.println("The original array: " + Arrays.toString(array));

              boolean br1 = false;
              boolean br2 = false;
              for (int i = 0; i < array.length - 1; i++) {
                     if (array[i] == 10 && array[i + 1] == 10) {
                            br1 = true;
                     }
                     if (array[i] == 20 && array[i + 1] == 20) {
                            br2 = true;
                     }
              }
              System.out.println(br1 != br2);

       }
}
