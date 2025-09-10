// Write a Java program to check if a given number is a Fibonacci number or not.

import java.util.Scanner;

public class CheckFibonacciNumber {

       public static boolean isFibonacci(int n) {
              int lastnum = 1;
              int currentnum = 2;
              int temp = 0;
              if (n <= 2) {
                     return true;
              }

              while (currentnum < n) {
                     temp = currentnum;
                     currentnum = lastnum + currentnum;
                     lastnum = temp;
                     if (currentnum == n) {
                            return true;
                     }
              }
              return false;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Is the number " + num + " is fibbonacci: " + isFibonacci(num));
              in.close();
       }
}
