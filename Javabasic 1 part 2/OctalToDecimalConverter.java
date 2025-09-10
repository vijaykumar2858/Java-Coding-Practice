// Write a Java program to convert a octal number to a decimal number.

import java.util.Scanner;

public class OctalToDecimalConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Octal number: ");
              int octNum = sc.nextInt();
              int remainder = 0;
              int decNum = 0;
              int i = 0;

              while (octNum != 0) {
                     remainder = octNum % 2;
                     octNum = octNum / 10;
                     decNum = decNum + (remainder * (int) Math.pow(8, i));
                     i++;
              }
              System.out.println("The decimal number from octal number is: " + decNum);

              sc.close();
       }
}
