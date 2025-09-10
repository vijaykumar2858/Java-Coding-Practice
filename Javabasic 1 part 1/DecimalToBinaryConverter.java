// Write a Java program to convert an integer number to a binary number.

import java.util.Scanner;

public class DecimalToBinaryConverter {
       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the decimal number: ");
              int DecNum = sc.nextInt();

              int base = 2;
              int i = 0;
              int[] remainder = new int[20];

              while (DecNum != 0) {
                     remainder[i++] = DecNum % base;
                     DecNum = DecNum / base;
              }
              --i;
              System.out.println("The converted binary number from decimal is: ");
              while (i >= 0) {
                     System.out.print(remainder[i--]);
              }

              sc.close();
       }
}
