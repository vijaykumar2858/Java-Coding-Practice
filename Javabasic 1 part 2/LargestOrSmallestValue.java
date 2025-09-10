// Write a Java program that accepts two integer values from the user and returns the largest value. However if the two values are the same, return 0 and find the smallest value if the two values have the same remainder when divided by 6.

import java.util.Scanner;

public class LargestOrSmallestValue {

       public static int largestOrSmallestValue(int x, int y) {
              if (x == y) {
                     return 0;
              }
              if (x % 6 == y % 6) {
                     return x < y ? x : y;
              }
              return x > y ? x : y;
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = input.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = input.nextInt();

              System.out.println("Result: "+largestOrSmallestValue(num1, num2));

              input.close();
       }
}
