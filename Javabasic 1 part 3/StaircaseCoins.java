// Write a Java program to form a staircase shape of n coins where every k-th row must have exactly k coins.

import java.util.Scanner;

public class StaircaseCoins {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a number: ");
              int num = input.nextInt();

              // Calculate the maximum number of complete rows means total of rows only have exact same coins. 
              double sqrtResult = Math.sqrt(8 * (long) num + 1); // Calculate the square root
              int numRows = (int) ((sqrtResult - 1) / 2); // Calculate the number of rows
              System.out.println("Number of complete rows: " + numRows);

              input.close();
       }
}
