// Write a Java program to create another string of 4 copies of the last 3 characters of the original string. The original string length must be 3 and above.

import java.util.Scanner;

public class RepeatLastThreeCharacters {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String str = input.nextLine();
              if (str.length() < 3) {
                     System.out.println("Enter a valid String have length more than 3.");
              } else {
                     String result = new String();
                     result = str.substring(str.length() - 3);
                     System.out.println(result + result + result + result);
              }

              input.close();
       }

}
