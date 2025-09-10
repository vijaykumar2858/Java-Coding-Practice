package Recursion;

// Write a Java recursive method to find the length of a given string.

import java.util.Scanner;

public class RecursiveStringLength {

       public static int string_length(String s) {
              return s.length();
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the string: ");
              String str = in.nextLine();

              System.out.println("The length of string \"" + str + "\" is " + string_length(str));
              in.close();
       }
}
