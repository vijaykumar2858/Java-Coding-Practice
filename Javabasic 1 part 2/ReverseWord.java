// Write a Java program to reverse a word.

import java.util.Scanner;

public class ReverseWord {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the Word: ");
              String str = input.nextLine();

              // Reverse word
              System.out.println("The reversed Word is : ");
              for (int i = str.length() - 1; i >= 0; i--) {
                     System.out.print(str.charAt(i));
              }

              input.close();
       }
}
