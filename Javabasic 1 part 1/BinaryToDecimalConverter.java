// Write a Java program to convert a binary number to a decimal number.

import java.util.Scanner;

public class BinaryToDecimalConverter {
       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Binary number: ");
              int binaryNum = sc.nextInt();
              int remainder = 0;
              int sum = 0;
              int i = 0;
              int base = 2;

              while (binaryNum != 0) {
                     remainder = binaryNum % base;
                     sum = sum + (remainder * (int) Math.pow(base, i));
                     binaryNum = binaryNum / 10;
                     i++;
              }

              System.out.println("The converted decimal number from binary is: " + sum);

              sc.close();
       }
}
