// Write a Java program to check whether a given number is a happy number or unhappy number.

import java.util.Scanner;

public class CheckHappyOrUnhappyNumber {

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

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter a number: ");
              int num = in.nextInt();

              if (isHappy(num)) {
                     System.out.print("Happy Number");
              } else {
                     System.out.print("Unhappy Number");
              }

              in.close();
       }
}
