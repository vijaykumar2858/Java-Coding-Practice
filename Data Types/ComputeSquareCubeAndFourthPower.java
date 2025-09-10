// Write a Java program that reads a number and displays the square, cube, and fourth power.

import java.util.Scanner;

public class ComputeSquareCubeAndFourthPower {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();

              System.out.println("The square is: " + (int) Math.pow(num, 2));
              System.out.println("The cube is: " + (int) Math.pow(num, 3));
              System.out.println("The fourth is: " + (int) Math.pow(num, 4));

              in.close();
       }
}
