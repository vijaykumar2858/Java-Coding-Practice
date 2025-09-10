// Write a Java method to count the number of digits in an integer with the value 2. The integer may be assumed to be non-negative.

import java.util.Scanner;

public class CountOccurrencesOfDigitTwoINInteger {

       public static int count_occurence(int n, int m) {
              int count = 0;
              while (n != 0) {
                     int remainder = n % 10;
                     n = n / 10;
                     if (remainder == m) {
                            count++;
                     }
              }
              return count;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();
              System.out.println("Enter the digit you want to count: ");
              int target = in.nextInt();

              System.out.println(count_occurence(num, target));
              in.close();
       }
}
