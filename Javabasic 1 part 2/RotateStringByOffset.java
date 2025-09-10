// Write a Java program that rotates a string by an offset (rotate from left to right.
// offset = no. of letters you have to move at the end of string from starting(left to right). 
// String: "abcdef"   Offset: 2   Output: "cdefab"
// String: "hello"    Offset: 3   Output:  "lohel"

import java.util.Scanner;

public class RotateStringByOffset {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = in.nextLine();
              System.out.println("Enter the offset: ");
              int offset = in.nextInt();

              String result = str.substring(offset) + str.substring(0, offset);
              System.out.println(result);

              in.close();
       }
}
