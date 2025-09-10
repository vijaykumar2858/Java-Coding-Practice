package Recursion;

import java.util.Scanner;

// Write a Java recursive method to reverse a given string.

public class RecursiveStringReversal {

       public static String reverse_string(String s, int i) {
              String space = "";
              if (i < 0) {
                     return space;
              }
              return s.charAt(i) + reverse_string(s, i - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the String: ");
              String str = in.nextLine();
              System.out.println("The reversed string is: " + reverse_string(str, str.length() - 1));
              in.close();
       }
}
