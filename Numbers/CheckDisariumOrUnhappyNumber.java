// Write a Java program to check whether a given number is a Disarium number or an unhappy number.
// Disarium number: a number defined by the following process : Sum of its digits powered with their respective position is equal to the original number.
// For example 175 is a Disarium number :As 1^1 + 3^2 + 5^3 = 135 | Some other DISARIUM are 89, 175, 518 etc.

import java.util.Scanner;

public class CheckDisariumOrUnhappyNumber {

       // Function to count the number of digits in a number
       public static int countDigits(int num) {
              return String.valueOf(num).length();
       }

       public static boolean isHappy(int num) {
              int remain, sum;
              while (num != 1 && num != 4) { // If a number reaches 4, it's stuck in a cycle
                     sum = 0;
                     while (num != 0) {
                            remain = num % 10;
                            sum += (remain * remain);
                            num /= 10;
                     }
                     num = sum; // Update num with new sum
              }
              return num == 1; // If we end at 1, it's happy
       }

       public static boolean isDisarium(int n) {
              int num = n;
              int digit = countDigits(n);
              int sum = 0;
              while (n != 0) {
                     int remain = n % 10;
                     sum = sum + (int) Math.pow(remain, digit);
                     n = n / 10;
                     digit--;
              }
              return sum == num;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("The number is Disarium : " + isDisarium(num));
              System.out.println("The number is Happy : " + isHappy(num));

              in.close();
       }
}
