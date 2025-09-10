// Write a Java program to convert a binary number to a hexadecimal number.

import java.util.Scanner;

public class BinaryToHexadecimalConverter {
       public static void main(String[] args) {
              // Taking input
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Binary number: ");
              int binary_Num = sc.nextInt();
              int r = 0; // r=remainder
              int decNum = 0;
              int i = 0;
              int j = 0;

              // converting binary to decimal
              while (binary_Num != 0) {
                     r = binary_Num % 2;
                     decNum = decNum + (r * (int) Math.pow(2, i));
                     binary_Num = binary_Num / 10;
                     i++;
              }

              // converting decimal to hexadecimal
              int[] remainder = new int[20]; // Getting remanider & storing in remainder array
              while (decNum != 0) {
                     remainder[j] = decNum % 16;
                     decNum = decNum / 16;

                     // to convert the decimal no. into ASCII values e.g (10=A in Hexdec) where ASCII value (65=A)
                     if (10 <= remainder[j] && remainder[j] <= 15) {
                            remainder[j] = remainder[j] + 55;
                     }
                     j++;
              }

              --j;

              // Printing output by reversing array & converting numbers into char using ASCII values
              System.out.println("The converted Hexadecimal number from binary is: ");
              while (j >= 0) {
                     if (65 <= remainder[j] && remainder[j] <= 70) {
                            System.out.print((char) remainder[j--]);
                     } else {
                            System.out.print(remainder[j--]);
                     }
              }

              sc.close();
       }
}
