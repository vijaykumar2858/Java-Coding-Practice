// Write a Java program to reverse a string.

import java.util.Scanner;

public class ReverseString {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String str = input.nextLine();

              // Reverse string
              System.out.println("The reversed String is : ");
              for (int i = str.length() - 1; i >= 0; i--) {
                     System.out.print(str.charAt(i));
              }

              input.close();
       }
}
