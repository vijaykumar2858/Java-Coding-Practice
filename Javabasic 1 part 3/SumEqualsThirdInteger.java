// Write a Java program to calculate the sum of any two integers and return true if the sum of any two is equal to a third integer.

import java.util.Scanner;

public class SumEqualsThirdInteger {

       public static boolean sumOfTwo(int x, int y, int z) {
              return (x == (y + z) || y == (x + z) || z == (x + y));
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input the first number: ");
              int num1 = input.nextInt();
              System.out.println("Input the second number: ");
              int num2 = input.nextInt();
              System.out.println("Input the third number: ");
              int num3 = input.nextInt();

              System.out.println("The result is: " + sumOfTwo(num1, num2, num3));

              input.close();
       }
}
