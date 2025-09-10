// Write a Java program to convert a octal number to a hexadecimal number.

import java.util.Scanner;

public class OctalToHexadecimalConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Octal number: ");
              int octNum = sc.nextInt();
              int remainder = 0;
              int decNum = 0;
              int i = 0;
              int j = 0;

              // octal to decimal
              while (octNum != 0) {
                     remainder = octNum % 2;
                     octNum = octNum / 10;
                     decNum = decNum + (remainder * (int) Math.pow(8, i));
                     i++;
              }

              // decimla to hexadecimal
              int[] hexNum = new int[20];
              while (decNum != 0) {
                     hexNum[j] = decNum % 16; // Getting remanider & storing in remainder array
                     decNum = decNum / 16;

                     // to convert the decimal no. into ASCII values e.g (10=A in Hexdec) where ASCII value (65=A)
                     if (10 <= hexNum[j] && hexNum[j] <= 15) {
                            hexNum[j] = hexNum[j] + 55;
                     }
                     j++;
              }

              --j;

              // Printing output by reversing array & converting numbers into char using ASCII values
              System.out.println("The converted Hexadecimal number from octal is: ");
              while (j >= 0) {
                     if (65 <= hexNum[j] && hexNum[j] <= 70) {
                            System.out.print((char) hexNum[j--]);
                     } else {
                            System.out.print(hexNum[j--]);
                     }
              }

              sc.close();
       }
}
