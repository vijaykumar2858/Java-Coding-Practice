// Write a Java program to divide two numbers and print them on the screen.

import java.util.Scanner;

public class DivisionOfTwoNumbers {
       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter numerator: ");
              int a = sc.nextInt();

              System.out.println("Enter denominator: ");
              int b = sc.nextInt();
              int c = a / b;
              System.out.println("The division is:" + c);

              sc.close();
       }
}
