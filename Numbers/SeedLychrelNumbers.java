// Write a Java program to find the number of seed Lychrel number candidates and related numbers for n in the range 1..10000 inclusive. (With a 500-iteration limit).

// Difficulty: medium ( hint : use Biginteger for large numbers instead of long or int)

// Lychrel number: a natural number that doesn't become a palindrome when you repeatedly reverse its digits and add the result. This process is called the 196-algorithm. eg. 13 --> 13+31=44 becomes palindrome.  57 --> 57+75=132 --> 132+321= 363 becomes palindrome.

// How do you find Lychrel numbers? 1. Use the 196-algorithm to reverse and add a number 2. Repeat the process until the number becomes a palindrome 3. If the number doesn't become a palindrome, it's a Lychrel number 
// Examples of Lychrel numbers: 196, 295, 394, 493, 592, 689, 691, 788, 790, and 879.

import java.math.BigInteger;

public class SeedLychrelNumbers {

       // Function to reverse the digits of a BigInteger
       public static BigInteger reverse(BigInteger n) {
              BigInteger reverse = BigInteger.ZERO;
              BigInteger ten = BigInteger.TEN;
              while (!n.equals(BigInteger.ZERO)) {
                     BigInteger[] divRem = n.divideAndRemainder(ten);
                     reverse = reverse.multiply(ten).add(divRem[1]);
                     n = divRem[0];
              }
              return reverse;
       }

       // Function to check if a number is a palindrome
       public static boolean isPalindrome(BigInteger n) {
              return n.equals(reverse(n));
       }

       public static boolean isLychrel(int number) {
              BigInteger num = BigInteger.valueOf(number);
              for (int i = 0; i < 500; i++) {
                     num = num.add(reverse(num));
                     if (isPalindrome(num)) {
                            return false;
                     }
              }
              return true;
       }

       public static void main(String[] args) {
              System.out.println("The Lychrel numbers are: ");
              for (int i = 1; i <= 10000; i++) {
                     if (isLychrel(i)) {
                            System.out.print(i + " ");
                     }
              }
       }
}
