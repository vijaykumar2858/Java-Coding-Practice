// Write a Java program to extract the first half of a even string.
// Test Data: Python
// Sample Output: Pyt

import java.util.Scanner;

public class ExtractFirstHalf {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String str = input.nextLine();
              
              if (str.length() % 2 != 0) {
                     System.out.println("Enter a valid String have EVEN length.");
              } else {
                     String result = new String();
                     int endIndex = str.length() / 2; // endindex is not executed in printing string 
                     result = str.substring(0, endIndex);
                     System.out.println("The first half is: " + result);
              }

              input.close();
       }
}
