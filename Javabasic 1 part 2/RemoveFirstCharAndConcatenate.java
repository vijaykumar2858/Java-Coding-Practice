// Write a Java program to create the concatenation of the two strings except removing the first character of each string. The length of the strings must be 1 and above.
// Test Data: Str1 = Python, Str2 = Tutorial
// Sample Output: ythonutorial

import java.util.Scanner;

public class RemoveFirstCharAndConcatenate {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first String: ");
              String str1 = input.nextLine();
              System.out.println("Enter the second String: ");
              String str2 = input.nextLine();

              String result = str1.substring(1) + str2.substring(1);
              System.out.println(result);

              input.close();
       }
}
