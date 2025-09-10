package Recursion;

// Write a Java recursive method to calculate the product of all numbers in an array.

public class RecursiveProductOfArrayElements {

       public static int product_elements_array(int[] arr, int index) {
              if (index == arr.length) {
                     return 1;
              }
              return arr[index] * product_elements_array(arr, index + 1);
       }

       public static void main(String[] args) {
              int[] array = { 1, 2, 3, 4, 5, 6,100,2 };

              System.out.println("The product of elements of array is: " + product_elements_array(array, 0));
       }
}
