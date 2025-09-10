// Write a Java program to check whether a number is an Armstrong Number or not.
// Armstrong number: It is a number that is equal to the sum of cubes of its digits. For example 0, 1, 153, 370, 371 and 407 are the Armstrong numbers

import java.util.Scanner;

public class CheckArmstrongNumber {

       public static boolean isArmstrong(int n) {
              int sum = 0, num = n;
              while (n != 0) {
                     int r = n % 10;
                     sum += (int) Math.pow(r, 3);
                     n = n / 10;
              }
              return num == sum;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Is this Armstrong number: " + isArmstrong(num));
              in.close();
       }
}
