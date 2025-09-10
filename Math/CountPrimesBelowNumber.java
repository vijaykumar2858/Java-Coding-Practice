// Write a Java program to count the number of prime numbers less than a given positive number.

import java.util.Scanner;

public class CountPrimesBelowNumber {

       public static boolean isPrime(int num) {
              int a = 0; // var for checking if condition of inside for loop is run or not 
              for (int i = 2; i <= num - 1; i++) {
                     if (num % i == 0) { // i is a factor of num ----> Non-prime
                            a = 1;
                            break;
                     }
              }
              if (a == 0) {
                     return true;
              } else {
                     return false;
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              int count = 0;
              for (int i = 2; i < num; i++) {
                     if (isPrime(i)) {
                            count++;
                     }
              }
              System.out.println("The number of prime numbers are: " + count);
              in.close();
       }
}
