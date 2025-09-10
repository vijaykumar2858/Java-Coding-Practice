// Write a Java program to calculate the median of a non-sorted array of integers.
// Original array: [10, 2, 38, 22, 38, 23]
// Median of the said array of integers: 30
// Original array: [10, 2, 38, 23, 38, 23, 21]
// Median of the said array of integers: 23

public class MedianOfArray {
       public static void main(String[] args) {
              int[] array = { 10, 2, 38, 23, 38, 23, 21 };

              int n = array.length;
              System.out.println(n);
              if (n % 2 != 0) { // n is odd
                     System.out.println("The median of the array is " + array[(n / 2)]);
              } else {
                     int median = (array[n / 2] + array[(n / 2) + 1]) / 2;
                     System.out.println("The median of the array is " + median);
              }
       }
}
