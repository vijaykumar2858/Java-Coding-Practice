// Write a Java program to test if the first and last element of two integer arrays are the same. The array length must be greater than or equal to 2.

public class FirstAndLastOfTwoArrays {
       public static void main(String[] args) {
              int[] array1 = { 10, 20, -30, 40, 50, 30 };
              int[] array2 = { 20, 20, -30, 40, 50, 10 };

              if (array1[0] == array2[array2.length - 1]) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
       }
}
