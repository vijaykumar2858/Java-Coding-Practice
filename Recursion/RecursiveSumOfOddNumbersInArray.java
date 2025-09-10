package Recursion;

// Write a Java recursive method to find the sum of all odd numbers in an array.

public class RecursiveSumOfOddNumbersInArray {

       public static int sum_of_odd(int[] arr, int index) {
              if (index == arr.length) {
                     return 0; // base case 
              }
              if (arr[index] % 2 != 0) {
                     return arr[index] + sum_of_odd(arr, index + 1);
              }
              return 0 + sum_of_odd(arr, index + 1);

       }

       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 4, 5, 6, 7, 8, 9, 10, 11, 12, 13, 14, 15 , 55};

              System.out.println("The sum of odd numbers are: " + sum_of_odd(array, 0));
       }
}
