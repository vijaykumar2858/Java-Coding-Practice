// Write a Java program to check whether a number is a Harshad Number or not.
// Harshad Number: a harshad number in a given number base, is an integer that is divisible by the sum of its digits when written in that base.
// Example: Number 200 is a Harshad Number because the sum of digits 2 and 0 and 0 is 2(2+0+0) and 200 is divisible by 2. Number 171 is a Harshad Number because the sum of digits 1 and 7 and 1 is 9(1+7+1) and 171 is divisible by 9.

import java.util.Scanner;

public class CheckHarshadNumber {

       public static boolean isHarshad(int n) {
              int num = n;
              int sum = 0;
              while (n != 0) {
                     sum = sum + (n % 10);
                     n = n / 10;
              }
              return (num % sum == 0);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("The number is Harshad : " + isHarshad(num));

              in.close();
       }
}
