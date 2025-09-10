// Write a Java program and compute the sum of an integer's digits.

import java.util.Scanner;

public class SumOfDigits {

       public static int Sum_of_digits(int num) {
              int sum = 0;
              while (num != 0) {
                     sum = sum + (num % 10);
                     num = num / 10;
              }
              return sum;
       }

       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int number = sc.nextInt();

              System.out.println("The sum of an integer's digits is: " + Sum_of_digits(number));

              sc.close();
       }
}
