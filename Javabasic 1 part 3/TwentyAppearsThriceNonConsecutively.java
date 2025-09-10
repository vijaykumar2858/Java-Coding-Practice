// Write a Java program to check if the value 20 appears three times and no 20's are next to each other in the array of integers.

public class TwentyAppearsThriceNonConsecutively {
       public static void main(String[] args) {
              int[] array = { 10, 20, 30, 20, 40, 20, 50 };

              int num = 20;
              int count = 0;
              for (int i = 0; i <= array.length - 3; i++) {
                     if (array[i] == num && array[i + 2] == num) {
                            if (array[i + 1] != num) {
                                   count++;
                            }
                     }
              }
              if (count == 2) { // because 2 pair of 20 means three times 20 NonConsecutively
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
       }
}
