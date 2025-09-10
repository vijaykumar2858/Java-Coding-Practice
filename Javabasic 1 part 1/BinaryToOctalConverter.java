// Write a Java program to convert a binary number to an octal number.

import java.util.Scanner;

public class BinaryToOctalConverter {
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

              // decimal to octal
              int[] remainder = new int[20]; // Getting remanider & storing in remainder array
              while (decNum != 0) {
                     remainder[j++] = decNum % 8;
                     decNum = decNum / 8;
              }

              --j;

              System.out.println("The converted octal number from binary is: ");
              while (j >= 0) {
                     System.out.print(remainder[j--]);
              }
              sc.close();
       }
}
