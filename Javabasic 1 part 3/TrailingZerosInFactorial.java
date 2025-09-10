// Write a Java program to compute the number of trailing zeros in a factorial.
// 7! = 5040, therefore the output should be 1, here n= 7
// 10! = 3628800, therefore the output should be 2, here n= 10
// Formula of trailing zeros in a factorial = (n/5) + (n/5^2) + (n/5^3) + ....... (n/5^k) till 5^k < n

import java.util.Scanner;

public class TrailingZerosInFactorial {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number for you want to find trailing zeros: ");
              int num = in.nextInt();

              int tZeros = 0;
              int i = 1;
              while (Math.pow(5, i) <= num) {
                     tZeros = tZeros + (num / (int) Math.pow(5, i));
                     i++;
              }

              System.out.println("The no. of trailing zeros are: " + tZeros);
              in.close();
       }
}
