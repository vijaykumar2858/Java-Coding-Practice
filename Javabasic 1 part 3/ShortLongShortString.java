// Write a Java program to create a string in the form of short_string + long_string + short_string from two strings. The strings must not have the same length.
// Test Data: Str1 = Python,  Str2 = Tutorial
// Sample Output: PythonTutorialPython

import java.util.Scanner;

public class ShortLongShortString {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first String: ");
              String str1 = input.nextLine();
              System.out.println("Enter the second String: ");
              String str2 = input.nextLine();

              if (str1.length() == str2.length()) {
                     System.out.println("Enter a valid Strings having different lengths.");
              } else {
                     if (str1.length() < str2.length()) {
                            System.out.println(str1 + str2 + str1);
                     } else {
                            System.out.println(str2 + str1 + str2);
                     }

              }

              input.close();
       }
}
