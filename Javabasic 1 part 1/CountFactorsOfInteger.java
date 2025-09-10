// Write a Java program to accept an integer and count the factors of the number.

import java.util.Scanner;

public class CountFactorsOfInteger {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = input.nextInt();
              int count = 0;

              for (int i = 1; i <= num; i++) {
                     if (num % i == 0) {
                            count++;
                     }
              }

              System.out.println("The factors of the number is : " + count);
              input.close();
       }
}
