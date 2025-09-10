// Write a Java program to print the sum of two numbers.

import java.util.Scanner;

public class SumofTwoNumbers {
       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("enter the 1st number");
              int a = sc.nextInt();
              System.out.println("enter the 1st number");
              int b = sc.nextInt();
              int c = a + b;
              System.out.println("The sum is: " + c);

              sc.close();
       }
}
