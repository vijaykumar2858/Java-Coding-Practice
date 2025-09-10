// Write a Java program that accepts two integers from the user and prints the sum, the difference, the product, the average, the distance (the difference between the integers), the maximum (the largest of the two integers), and the minimum (the smallest of the two integers).

import java.util.Scanner;

public class ArithmeticOperationsOnTwoIntegers {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = in.nextInt();

              System.out.println("Sum of two integers: " + (num1 + num2));
              System.out.println("Difference of two integers: " + (int) Math.abs(num1 - num2));
              System.out.println("Product of two integers: " + (num1 * num2));
              System.out.println("Average of two integers: " + (num1 + num2) / 2f);

              System.out.println("Distance of two integers: " + (int) Math.abs(num1 - num2));
              System.out.println("Max integer : " + Math.max(num1, num2));
              System.out.println("Min integer : " + Math.min(num1, num2));

              in.close();
       }
}
