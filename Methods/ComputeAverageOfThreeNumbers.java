// Write a Java method to compute the average of three numbers.

import java.util.Scanner;

public class ComputeAverageOfThreeNumbers {

       public static int average(int n1, int n2, int n3) {
              int average = (n1 + n2 + n3) / 3;
              return average;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = in.nextInt();
              System.out.println("Enter the third number: ");
              int num3 = in.nextInt();

              System.out.println("The average of three numbers is : " + average(num1, num2, num3));

              in.close();
       }
}
