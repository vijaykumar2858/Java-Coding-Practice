// Write a Java program to multiply two binary numbers.

import java.util.Scanner;

public class BinaryMultiplication {
       public static void main(String[] args) {

              // Taking Input
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter 1st binary number: ");
              int binary1 = sc.nextInt();
              System.out.println("Enter 2nd binary number: ");
              int binary2 = sc.nextInt();
              System.out.println("The multiplication is: " + (binary1 * binary2));

              sc.close();
       }
}
