// Write a Java program to calculate the modules(remainder) of two numbers without using any inbuilt modulus operator.

import java.util.Scanner;

public class CustomModulus {
       public static int customModulus(int num1, int num2) {
              int x = 0;
              if (num1 > num2) {
                     x = num1 % num2;
              } else {
                     x = num2 % num1;
              }
              return x;
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = input.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = input.nextInt();

              System.out.println(customModulus(num1, num2));

              input.close();
       }
}
