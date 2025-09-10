// Write a Java program to convert a string into lowercase.

import java.util.Scanner;

public class ConvertToLowercase {

       /* public static void convertToLowercase(String str) {
              char[] charArray = str.toCharArray(); // converting string into char array
              String result = new String(); // string to store the result in lowercase

              // for each loop: which travel at each element(char) through var ch of charArray & lowercase the letters
              for (char ch : charArray) {
                     result += Character.toLowerCase(ch);
              }

              System.out.println(result);
       } */

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a sentence: ");
              String str = input.nextLine();
              System.out.println(str.toLowerCase());

              // convertToLowercase(str); // calling function

              input.close();
       }
}
