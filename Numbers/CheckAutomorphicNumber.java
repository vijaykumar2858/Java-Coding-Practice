// Write a Java program to check whether a number is an automorphic number or not.
// Automorphic number: a number whose square "ends" in the same digits as the number itself. For example, 5^2 = 25, 6^2 = 36, 76^2 = 5776, and 890625^2 = 793212890625, so 5, 6, 76 and 890625 are all automorphic numbers. 

import java.util.Scanner;

// Solution 1: Long method without using inbuilt function

/* public class CheckAutomorphicNumber {

       // Function to count the number of digits in a given number
       public static int countDigits(int num) {
              return String.valueOf(num).length(); // Convert number to string and return its length
       }

       // Function to check if the last digits of the squared number match the original number
       public static boolean isSameDigit(String originalStr, String sqrStr, int numLen) {
              int length = sqrStr.length(); // Get the length of the squared number
              String lastDigits = sqrStr.substring(length - numLen, length); // Extract the last 'numLen' digits

              // Check if the extracted last digits match the original number
              return originalStr.equals(lastDigits);
       }

       // Function to check if a number is Automorphic
       public static boolean isAutomorphic(int n) {
              int digit = countDigits(n); // Get the number of digits in 'n'
              long sqrnum = (long) Math.pow(n, 2); // Compute the square of 'n' using long to prevent overflow

              // Check if the last digits of the squared number match the original number
              return isSameDigit(Integer.toString(n), Long.toString(sqrnum), digit);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("The number is Automorphic: " + isAutomorphic(num));

              in.close();
       }
} */

// Solution 2: Short method using inbuilt function

public class CheckAutomorphicNumber {
       public static void main(String args[]) {
              Scanner sc = new Scanner(System.in);
              System.out.print("Input a number : ");
              int num = sc.nextInt();
              int sq_num = num * num;

              String str_num = Integer.toString(num);
              String square = Integer.toString(sq_num);

              if (square.endsWith(str_num))
                     System.out.println("Automorphic Number.");
              else
                     System.out.println("Not an Automorphic Number.");

              sc.close();
       }

}