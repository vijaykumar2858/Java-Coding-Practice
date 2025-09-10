// Write a Java program to calculate the Binomial Coefficient of two positive numbers.

// Formula : B.C of (n=10,k=2) = n! / k! (n-k)! = 45

import java.util.Scanner;

public class CalculateBinomialCoefficient {

       public static float fact(int num) {
              if (num == 1) {
                     return 1;
              }
              return num * fact(num - 1);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number(n): ");
              int n = in.nextInt();
              System.out.print("Enter the number(k): ");
              int k = in.nextInt();

              float result = fact(n) / (fact(k) * (fact(n - k)));
              System.out.println("Binomial Coefficient of the said numbers " + result);
              in.close();
       }
}
