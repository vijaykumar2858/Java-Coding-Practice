// Write a Java program to check if a specified array of integers contains 10 or 30.

import java.util.Arrays;

public class ContainsTenOrThirty {
       public static void main(String[] args) {
              int[] array = { 5, 9, 10, 20, 30, 40, 50, 60 };
              System.out.println("Array: " + Arrays.toString(array));

              boolean bool = false;
              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] == 10 || array[i] == 30) {
                            bool = true;
                     }
              }
              System.out.println(bool);

       }
}
