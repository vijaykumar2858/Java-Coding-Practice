// Write a Java program to print all the prime factors of a given number.

import java.util.Scanner;

public class PrimeFactorsOfNumber {

       public static boolean isPrime(int num) {
              int count = 0;
              for (int j = 2; j < num; j++) {
                     if (num % j == 0) {
                            count++;
                            break;
                     }
              }
              if (count == 0) {
                     return true;
              } else {
                     return false;
              }
       }

       public static void PrimeFactors(int num) {
              for (int i = 2; i <= num / 2; i++) {
                     if (isPrime(i)) {
                            if (num % i == 0) {
                                   System.out.print(i + " ");
                            }
                     }
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              System.out.print("The prime factors of number " + num + " are ");
              PrimeFactors(num);
              in.close();
       }
}
