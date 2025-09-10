// Write a Java method to find all twin prime numbers less than 100.
// • Twin primes are primes whose difference is 2, and only one composite number in between them • 29, 31 are twin prime numbers • Difference is: 31-29 = 2
// NOTE: if a number is not divided by from 2 to square root of num then it is prime therefor check from 2 to sqrt(num)

import java.util.Scanner;

public class FindTwinPrimesLessThanHundread {

       // check any number is prime or not
       public static boolean is_prime(int num) {
              for (int j = 2; j < num; j++) {
                     if (num % j == 0) {
                            return false;
                     }
              }
              return true;
       }

       // print twin prime numbers
       public static void find_twin_primes(int n) {
              for (int i = 2; i < n; i++) {
                     if (is_prime(i) && is_prime(i + 2)) {
                            System.out.printf("(%d, %d)\n", i, i + 2);
                     }
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the final no: ");
              int endnum = in.nextInt();

              find_twin_primes(endnum);
              in.close();
       }
}
