// Write a Java program to find the Excel column name that corresponds to a given column number (integer value).

import java.util.Scanner;

public class ExcelColumnfromNumber {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();

              String str = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
              System.out.println("Excel Column: " + str.charAt(num - 1));
              in.close();
       }
}
