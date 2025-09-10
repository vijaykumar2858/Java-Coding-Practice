// Write a Java program to check if an array of integers contains three increasing adjacent numbers.

public class ThreeIncreasingAdjacentNumbers {
       public static void main(String[] args) {
              int[] array = { 10, 11, 13, 14, 15 };
              boolean bool = false;

              for (int i = 0; i <= array.length - 3; i++) {
                     if (array[i] + 1 == array[i + 1] && array[i + 1] + 1 == array[i + 2]) {
                            bool = true;
                     }
              }
              System.out.println(bool);
       }
}
