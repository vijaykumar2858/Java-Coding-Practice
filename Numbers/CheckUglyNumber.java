// Write a Java program to check whether a given number is ugly.

// In number system, ugly numbers are positive numbers whose "only prime factors" are 2, 3 or 5. First 10 ugly numbers are 1, 2, 3, 4, 5, 6, 8, 9, 10, 12. By convention, 1 is included.
// Test Date:Input an integer number: 235
// Expected Output : It is not an ugly number.

// ANSWER: The method iteratively divides the number by 2, 3, and 5 as long as it is divisible by these factors. This process removes all occurrences of these prime factors from the number.
// Final Check: After removing all 2s, 3s, and 5s, if the number is reduced to 1, it means its only prime factors were 2, 3, or 5, and thus it is an ugly number. Otherwise, it is not.

import java.util.Scanner;

public class CheckUglyNumber {
       public static void isUgly(int n) {
              if (n <= 0) {
                     System.out.print("Input a correct number.");
              }
              int x = 0;
              while (n != 1) {
                     if (n % 5 == 0) {
                            n /= 5;
                     } else if (n % 3 == 0) {
                            n /= 3;
                     } else if (n % 2 == 0) {
                            n /= 2;
                     } else {
                            System.out.print("It is not an ugly number.");
                            x = 1;
                            break;
                     }
              }
              if (x == 0) {
                     System.out.print("It is an ugly number.");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter an number: ");
              int num = in.nextInt();

              isUgly(num);
              in.close();
       }
}
