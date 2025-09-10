// Write a Java program to check whether a number is a Luck number or not.

// Answer: (1) The program checks if all digits in n are unique. (2) If any digit repeats, it returns false. (3) Otherwise, it returns true.
// Since all digits (2 and 5) are unique, 25 is a Lucky Number according to the program's definition.

import java.util.Scanner;

public class CheckLuckyNumber {

       public static boolean isLucky(int n) {
              //Create an array of size 10 to initialize all elements false to check if a digit is already seen or not. 
              boolean temp[] = new boolean[10];
              for (int i = 0; i < 10; i++)
                     temp[i] = false;
              while (n > 0) {
                     // Find the last digit 
                     int digit = n % 10;
                     // Return false if digit is already seen,  
                     if (temp[digit])
                            return false;
                     temp[digit] = true;
                     n = n / 10;
              }
              return true;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Is this a lucky number: " + isLucky(num));
              in.close();
       }
}
