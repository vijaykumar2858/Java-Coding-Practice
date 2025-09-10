// Write a Java program to create a string taking the first three characters from a given string. If the string length is less than 3 use "#" as substitute characters.
// Test Data: Str1 = " "
// Sample Output: ###

import java.util.Scanner;

public class FirstThreeCharsOrHashtag {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = input.nextLine();

              if (str.length() >= 3) {
                     System.out.println(str.substring(0, 3));
              } else if (str.length() == 2) {
                     System.out.println(str.substring(0) + "#");
              } else if (str.length() == 1) {
                     System.out.println(str.substring(0) + "##");
              } else {
                     System.out.println("###");
              }

              input.close();
       }
}
