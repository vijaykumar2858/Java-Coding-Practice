// Write a Java program to check if a number is a palindrome or not.

import java.util.Scanner;

public class CheckPalindromeNumber {

       public static String reverse(String str) {
              String result = "";
              for (int j = str.length() - 1; j >= 0; j--) {
                     result += str.charAt(j);
              }
              return result;
       }

       public static boolean isPalindrome(int n) {
              String str = Integer.toString(n);
              return str.equals(reverse(str));
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              if (isPalindrome(num)) {
                     System.out.println("The number is palindrome");
              } else {
                     System.out.println("The number is not palindrome");

              }

              in.close();
       }
}
