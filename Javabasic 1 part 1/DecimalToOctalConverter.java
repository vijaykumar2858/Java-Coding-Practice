// Write a Java program to convert a decimal number to an octal number.

import java.util.Scanner;

public class DecimalToOctalConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Decimal number: ");
              int decNum = sc.nextInt();
              int i = 0;
              int base = 8;
              int[] remainder = new int[20];

              while (decNum != 0) {
                     remainder[i++] = decNum % base;
                     decNum = decNum / base;
              }

              --i;

              System.out.println("The converted octal number from decimal is: ");
              while (i >= 0) {
                     System.out.print(remainder[i--]);
              }
              sc.close();
       }
}
