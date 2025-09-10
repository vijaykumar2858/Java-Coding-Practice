// Write a Java recursive method to calculate the nth Fibonacci number.
// FORMULA : fibo(nth) = fibo(n-1)+fibo(n-2);
// Fibbonaci series : 1 1 2 3 5 8 13 21 34 55 ........
// Fibbonaci nth num: 1 2 3 4 5 6 7  8  9  10 ........

package Recursion;

import java.util.Scanner;

public class RecursiveNthFibonacciNumber {

       public static int fibo(int n) {
              if (n <= 2) {
                     return 1;
              }
              return fibo(n - 1) + fibo(n - 2);

       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The " + num + "th fibbonaci number is " + fibo(num));
              in.close();
       }
}
