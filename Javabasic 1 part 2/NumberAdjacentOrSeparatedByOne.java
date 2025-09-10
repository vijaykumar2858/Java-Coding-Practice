// Write a Java program to check if an array of integers contains two same numbers separated by one element.

public class NumberAdjacentOrSeparatedByOne {
       public static void main(String[] args) {
              int[] array = { 10, 20, 30, 40, 50, 60, 70, 60 };

              int num = 60;
              boolean bool = false;
              for (int i = 0; i <= array.length - 3; i++) {
                     if (array[i] == num && array[i + 2] == num) {
                            System.out.println("True");
                            bool = true;
                     }
              }
              if (bool == false) {
                     System.out.println("False");
              }
       }
}
