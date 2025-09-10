// Write a Java program to count letters, spaces, numbers and other characters in an input string.
// Dificulty : Medium

// Solution 1 : Using inbuilt String methods( .isLetter, .isDigit, .isSpaceChar)

import java.util.Scanner;

public class CountCharactersInString {
       public static void count(String str) {
              int letter = 0;
              int space = 0;
              int number = 0;
              int other = 0;

              for (int i = 0; i <= str.length() - 1; i++) {
                     char ch = str.charAt(i);

                     if (Character.isLetter(ch)) {
                            letter++;
                     } else if (Character.isSpaceChar(ch)) {
                            space++;
                     } else if (Character.isDigit(ch)) {
                            number++;
                     } else {
                            other++;
                     }

              }
              System.out.println("The string is : " + str);
              System.out.println(
                            "letter: " + letter + "\nspace: " + space + "\nnumber: " + number + "\nother: " + other);
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String inputString = input.nextLine();
              count(inputString);
              input.close();
       }
}

// Solution 2 : Without using inbuilt methods

/* import java.util.Scanner;

public class CountCharactersInString {
       public static void count(String str) {
              int letter = 0;
              int space = 0;
              int number = 0;
              int other = 0;
              char space1 = ' ';
              String digits = "0123456789";

              for (int i = 0; i <= str.length() - 1; i++) {
                     char ch = str.charAt(i);
                     int d = digits.indexOf(ch);

                     if (Character.isLetter(ch)) {
                            letter++;
                     } else if (ch == space1) {
                            space++;
                     } else if (d != -1) { // if d!=-1 means char ch have value as integer 
                            number++;
                     } else {
                            other++;
                     }

              }
              System.out.println("The string is : " + str);
              System.out.println(
                            "letter: " + letter + "\nspace: " + space + "\nnumber: " + number + "\nother: " + other);
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String inputString = input.nextLine();
              count(inputString);
              input.close();
       }
} */
