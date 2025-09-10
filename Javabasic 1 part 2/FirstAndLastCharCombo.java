// Write a Java program to create a string taking the first and last characters from two given strings. If the length of each string is 0 use "#" for missing characters.

import java.util.Scanner;

public class FirstAndLastCharCombo {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first String: ");
              String str1 = input.nextLine();
              System.out.println("Enter the second String: ");
              String str2 = input.nextLine();

              if (str1.length() == 0 && str2.length() == 0) {
                     System.out.println("##");
              } else if (str1.length() == 0) {
                     System.out.println("#" + str2.charAt(str2.length() - 1));
              } else if (str2.length() == 0) {
                     System.out.println(str1.charAt(0) + "#");
              } else {
                     System.out.println("" + str1.charAt(0) + str2.charAt(str2.length() - 1));
              }

              input.close();
       }
}

// ERROR in line:System.out.println(str1.charAt(0)+str2.charAt(str2.length()-1));
// charAt(0) returns a character (char type). In System.out.println(str1.charAt(0) + str2.charAt(str2.length()-1)), Java performs arithmetic addition because char values are treated as their ASCII values.

// FIX: Use String Concatenation ("" + char + char)
// System.out.println("" + str1.charAt(0) + str2.charAt(str2.length() - 1));
