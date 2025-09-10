// Write a Java program that accepts three integers from the user. It returns true if the second number is higher than the first number and the third number is larger than the second number. If "abc" is true, the second number does not need to be larger than the first number.

import java.util.Scanner;

public class NumberComparisonLogic {

       public static boolean numberComparison(int x, int y, int z) {
              return (x < y && y < z);
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input the first number: ");
              int num1 = input.nextInt();
              System.out.println("Input the second number: ");
              int num2 = input.nextInt();
              System.out.println("Input the third number: ");
              int num3 = input.nextInt();

              System.out.println("The result is: " + numberComparison(num1, num2, num3));

              input.close();
       }
}
