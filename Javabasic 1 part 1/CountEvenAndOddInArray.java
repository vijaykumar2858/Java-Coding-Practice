// Write a Java program to count the number of even and odd elements in a given array of integers.

public class CountEvenAndOddInArray {
       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10 };
              int evenCount = 0;
              int oddCount = 0;

              for (int i = 0; i <= array.length - 1; i++) {
                     if (array[i] % 2 == 0) {
                            evenCount++;
                     } else {
                            oddCount++;
                     }
              }

              System.out.println("Number of even elements: " + evenCount);
              System.out.println("Number of odd elements: " + oddCount);
       }
}
