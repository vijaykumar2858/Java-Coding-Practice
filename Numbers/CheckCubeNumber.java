// Write a Java program to check if a number is a cube or not.

import java.util.Scanner;

public class CheckCubeNumber {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              int cube = 0, i = 1, a = 0;
              while (cube < num) {
                     cube = (int) Math.pow(i, 3);
                     if (cube == num) {
                            System.out.println("Number is a cube");
                            a = 1;
                     }
                     i++;
              }
              if (a == 0) {
                     System.out.println("Number is not cube");
              }

              in.close();
       }
}
