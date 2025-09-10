// Write a Java program to test if the first and last elements of an array of integers are the same. The array length must be broader than or equal to 2.

public class FirstAndLastElementSame {
       public static void main(String[] args) {
              int[] array = { 10, 20, -30, 40, 50, 10 };

              if (array[0] == array[array.length - 1]) {
                     System.out.println("True");
              } else {
                     System.out.println("false");
              }
       }
}
