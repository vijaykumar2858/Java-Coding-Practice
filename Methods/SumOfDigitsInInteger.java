
import java.util.Scanner;

// Write a Java method to compute the sum of digits in an integer.

public class SumOfDigitsInInteger {

       public static int sum_of_digits(int n) {
              int sum = 0;
              while (n != 0) {
                     sum = sum + (n % 10);
                     n = n / 10;
              }
              return sum;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();

              System.out.println("the sum of digits are " + sum_of_digits(num));

              in.close();
       }
}
