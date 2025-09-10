// Write a Java method to check whether every digit of a given integer is even. Return true if every digit is even otherwise false.

import java.util.Scanner;

public class CheckAllDigitsAreEven {

       public static void is_all_digit_even(int num) {
              while (num != 0) {
                     int n = num % 10;
                     if (n % 2 == 0) {
                            num = num / 10;
                     } else {
                            break;
                     }
              }
              if (num == 0) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int n = in.nextInt();
              System.out.println("Check whether every digit of the said integer is even or not!");
              is_all_digit_even(n);

              in.close();
       }
}
