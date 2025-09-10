// Write a Java program that accepts an integer (n) and computes the value of n+nn+nnn.

import java.util.Scanner;

public class ComputSum {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the number you want to compute: ");
              int num = input.nextInt();
              System.out.println(num + " + " + num + "" + num + " + " + num + "" + num + "" + num);

              input.close();
       }
}
