// Write a Java program to print the ASCII value of a given character.

import java.util.Scanner;

public class ASCIIValueFinder {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the character: ");
              int ch = input.next().charAt(0);
              System.out.println("The ASCII value of given character is : " + ch);

              input.close();
       }
}
