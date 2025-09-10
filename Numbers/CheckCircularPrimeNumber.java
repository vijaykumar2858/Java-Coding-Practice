// Write a Java program to check if a given number is a circular prime or not.
// Circular Prime : A circular prime is a prime number with the property that the number generated at each intermediate step when cyclically permuting its (base 10) digits will be prime.
// 197 is a circular prime because 197, 971, and 719 are all prime. This means moving the first digit to the end and repeating this process until you return to the original number. Rotating the digits: 197 -> 971 -> 719.  All three numbers (197, 971, and 719) are prime, making 197 a circular prime. 

// Difficulty : Medium (in rotating number and checking prime or not every time)

import java.util.Scanner;

public class CheckCircularPrimeNumber {

       public static boolean isPrime(int num) { // checking prime or not
              int count = 0;
              for (int j = 2; j < num; j++) {
                     if (num % j == 0) {
                            count++;
                            break;
                     }
              }
              return count == 0;
       }

       // Function to generate circular permutations of a number
       public static int rotateNumber(int num) {
              String str = Integer.toString(num);
              return Integer.parseInt(str.substring(1) + str.charAt(0));
       }

       // Function to check if a number is a circular prime
       public static boolean isCircularPrime(int n) {
              int num = n;
              int digitCount = Integer.toString(n).length();

              // Check all circular permutations
              for (int i = 0; i < digitCount; i++) {
                     if (!isPrime(num)) {
                            return false; // If any permutation is not prime, return false
                     }
                     num = rotateNumber(num); // Rotate number
              }
              return true; // If all rotations are prime, it's a circular prime
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Is the number Circular Prime? " + isCircularPrime(num));

              in.close();
       }
}
