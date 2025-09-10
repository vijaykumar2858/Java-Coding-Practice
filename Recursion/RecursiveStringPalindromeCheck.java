package Recursion;

// Write a Java recursive method to check if a given string is a palindrome.
// Difficulty: Medium

import java.util.Scanner;

public class RecursiveStringPalindromeCheck {

       public static boolean is_palindrome(String s, int i, int j) {
              if (i >= j) {
                     return true; // Base case
              }

              if (s.charAt(i) != s.charAt(j)) {
                     return false; // If characters at both ends are different, it's not a palindrome
              }

              return is_palindrome(s, i + 1, j - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the String: ");
              String str = in.nextLine();
              System.out.println("The string is palindrome: " + is_palindrome(str, 0, str.length() - 1));
              in.close();
       }
}
