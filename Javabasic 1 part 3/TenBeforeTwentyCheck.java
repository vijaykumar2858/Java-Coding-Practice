// Write a Java program to check if there is a 10 in an array of integers with a 20 somewhere later on.

public class TenBeforeTwentyCheck {
       public static void main(String[] args) {
              int[] array = { 1, 4, 8, 9, 20, 13, 15, 17, 19, 10, 25 };

              int a = 0;
              int b = 0;
              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] == 10) {
                            a = i;
                     }
                     if (array[i] == 20) {
                            b = i;
                     }
              }
              if (a < b && a > 0) {
                     System.out.println("True");
              } else {
                     System.out.println("false");
              }
       }
}
