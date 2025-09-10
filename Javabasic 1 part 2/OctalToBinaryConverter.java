// Write a Java program to convert a octal number to a binary number.

import java.util.Scanner;

public class OctalToBinaryConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Octal number: ");
              int octNum = sc.nextInt();
              int r = 0;
              int decNum = 0;
              int i = 0;
              int j = 0;

              // Octal to decimal
              while (octNum != 0) {
                     r = octNum % 2;
                     octNum = octNum / 10;
                     decNum = decNum + (r * (int) Math.pow(8, i));
                     i++;
              }

              // decimal to binary
              int[] remainder = new int[20];
              while (decNum != 0) {
                     remainder[j++] = decNum % 2;
                     decNum = decNum / 2;
              }
              --j;
              System.out.println("The converted binary number from octal is: ");
              while (j >= 0) {
                     System.out.print(remainder[j--]);
              }

              sc.close();
       }
}
