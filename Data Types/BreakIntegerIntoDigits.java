// Write a Java program to break an integer into a sequence of digits.

import java.util.Scanner;

public class BreakIntegerIntoDigits {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num1 = in.nextInt();
              int num2 = num1;

              // count size for array
              int i = 0;
              while (num1 != 0) {
                     num1 = num1 / 10;
                     i++;
              }

              // store the digits of number in array 
              int[] array = new int[i];
              while (num2 != 0) {
                     array[--i] = num2 % 10;
                     num2 = num2 / 10;
              }

              // print the array 
              for (int j = 0; j <= array.length - 1; j++) {
                     System.out.print(array[j] + " ");
              }

              in.close();
       }

}
