// Write a Java program to get the first occurrence of a string within a given string.
// Input: Main string: "hello world"
//        Substring to find: "world"
// Output: First occurrence at index: 6 (means index of first letter of substring)

import java.util.Scanner;

public class FirstOccurrenceInString {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the main String: ");
              String str1 = in.nextLine();
              System.out.println("Enter the subString to find: ");
              String str2 = in.nextLine();

              // Finding the first occurrence using indexOf()
              int index = str1.indexOf(str2);

              if (index != -1) {
                     System.out.println("First occurrence at index: " + index);
              } else {
                     System.out.println("Substring not found");
              }

              in.close();
       }
}
