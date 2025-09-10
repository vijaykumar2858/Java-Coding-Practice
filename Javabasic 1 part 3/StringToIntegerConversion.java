// Write a Java program to convert a string to an integer.

import java.util.Scanner;

public class StringToIntegerConversion {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input the number (String): ");
              String str = input.nextLine();
              int result = Integer.parseInt(str);
              System.out.println("The integer value is " + result);

              input.close();
       }
}

// 1. Integer.parseInt(str)

// Integer is a wrapper class for the primitive type int.
// parseInt(String str) is a static method of the Integer class that converts a String to an int.
// The str should contain a valid integer (e.g., "123", "-456") in decimal format.
// If str is not a valid integer (e.g., "abc", "12.3"), it throws a NumberFormatException.