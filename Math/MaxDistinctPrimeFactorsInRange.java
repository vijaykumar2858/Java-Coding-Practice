// Write a Java program to find the number with the maximum number of distinct prime factors in a given range.

import java.util.Scanner;

public class MaxDistinctPrimeFactorsInRange {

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

       public static int count(int start, int end) {
              int max = 0;
              int target = 0;
              for (int i = start; i <= end; i++) {
                     int count = 0;
                     for (int j = 2; j <= i; j++) {
                            if (isPrime(j)) {
                                   if (i % j == 0) {
                                          count++;
                                   }
                            }
                     }
                     if (count > max) {
                            max = count;
                            target = i;
                     }
              }
              return target;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the intial range: ");
              int start = in.nextInt();
              System.out.print("Enter the final range: ");
              int end = in.nextInt();

              System.out.println("Maximum number of distinct prime factors of the said range: " + count(start, end));
              in.close();
       }
}
