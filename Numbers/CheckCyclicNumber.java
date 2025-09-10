// Write a Java program to check if a number is cyclic or not.
// A cyclic number is an integer in which cyclic permutations of the digits are successive multiples of the number. The most widely known are 142857:
// 142857 × 1 = 142857
// 142857 × 2 = 285714
// 142857 × 3 = 428571
// 142857 × 4 = 571428
// 142857 × 5 = 714285
// 142857 × 6 = 857142

import java.util.Scanner;

public class CheckCyclicNumber {

       // Function to check if two strings are cyclic permutations of each other
       public static boolean isPermutation(String original, String multiplestr) {
              return (original + original).contains(multiplestr); // Double the original and check rotation
       }

       // Function to check if a number is cyclic
       public static boolean isCyclic(int n) {
              String original = Integer.toString(n);
              int digitCount = original.length();

              // Check cyclic permutations of `n * i` (from 1 to digitCount)
              for (int i = 1; i <= digitCount; i++) {
                     int multiple = n * 1;
                     String multiplrStr = Integer.toString(multiple);

                     // The multiple must be the same length as the original number
                     if (multiplrStr.length() != digitCount) {
                            return false;
                     }

                     // Check if it's a cyclic permutation of the original number
                     if (!isPermutation(original, multiplrStr)) {
                            return false;
                     }
              }
              return true;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              boolean bool = isCyclic(num);
              if (bool == true) {
                     System.out.println("It is a cyclic number");
              } else {
                     System.out.println("It is not cyclic number");
              }

              in.close();
       }
}
