// Write a Java program to take the last three characters from a given string. It will add the three characters at both the front and back of the string. String length must be greater than three and more.
// Test data: "Python" will be "honPythonhon"

import java.util.Scanner;

public class AddLastThreeCharsToBothEnds {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String str = input.nextLine();

              String threeChars = str.substring(str.length() - 3);
              System.out.println(threeChars + str + threeChars);

              input.close();
       }
}
