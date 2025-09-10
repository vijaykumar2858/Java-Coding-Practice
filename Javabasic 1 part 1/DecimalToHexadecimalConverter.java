// Write a Java program to convert a decimal number to a hexadecimal number.
// dificulty:Medium

import java.util.Scanner;

public class DecimalToHexadecimalConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Decimal number: ");
              int decNum = sc.nextInt();
              int i = 0;
              int base = 16;
              int[] remainder = new int[20];

              // Getting remanider & storing in remainder array
              while (decNum != 0) {
                     remainder[i] = decNum % base;
                     decNum = decNum / base;

                     // to convert the decimal no. into ASCII values e.g (10=A in Hexdec) where ASCII value (65=A)
                     if (10 <= remainder[i] && remainder[i] <= 15) {
                            remainder[i] = remainder[i] + 55;
                     }
                     i++;
              }

              --i;

              // Printing output by reversing array & converting numbers into char using ASCII values
              System.out.println("The converted Hexadecimal number from decimal is: ");
              while (i >= 0) {
                     if (65 <= remainder[i] && remainder[i] <= 70) {
                            System.out.print((char) remainder[i--]);
                     } else {
                            System.out.print(remainder[i--]);
                     }
              }

              sc.close();
       }
}