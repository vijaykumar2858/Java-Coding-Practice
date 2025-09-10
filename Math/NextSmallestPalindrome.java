// Write a Java program to find the next smallest palindrome.

import java.util.Scanner;

public class NextSmallestPalindrome {

       // Function to reverse the digits of a number
       public static int reverse_nums(int n) {
              int reverse = 0;
              while (n != 0) {
                     int remainder = n % 10;
                     reverse = reverse * 10 + remainder;
                     n = n / 10;
              }
              return reverse;
       }

       // Function to find the next smallest palindrome number
       public static int palindrome(int pd1) {
              if (pd1 == reverse_nums(pd1)) {
                     pd1 += 1;
              }
              boolean bool = false;
              while (bool == false) {
                     if (pd1 == reverse_nums(pd1)) {
                            bool = true;
                            break;
                     }
                     pd1++;
              }
              return pd1;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a numnber: ");
              int pd1 = in.nextInt();

              System.out.println("The next smallest palindrome number is: " + palindrome(pd1));
              in.close();
       }
}
