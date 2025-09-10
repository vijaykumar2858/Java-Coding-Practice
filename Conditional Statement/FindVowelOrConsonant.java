// Write a Java program that requires the user to enter a single character from the alphabet. Print Vowel or Consonant, depending on user input. If the user input is not a letter (between a and z or A and Z), or is a string of length > 1, print an error message.

import java.util.Scanner;

public class FindVowelOrConsonant {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter a character: ");
              String s = in.next().toLowerCase();

              if (s.length() > 1 || !Character.isLetter(s.charAt(0))) {
                     System.out.println("Error: Please enter a single letter from A-Z or a-z.");
              } else {
                     char ch = s.charAt(0);
                     if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                            System.out.println("Vowel");
                     } else {
                            System.out.println("Constant");
                     }
              }

              in.close();
       }
}
