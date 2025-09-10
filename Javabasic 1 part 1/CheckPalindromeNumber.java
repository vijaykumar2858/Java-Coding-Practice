// Write a Java program to check if a positive number is a palindrome or not.
// Difficulty : Medium 

// Solution 1: Using reverse number or short method

import java.util.Scanner;

public class CheckPalindromeNumber {

       // Function to reverse the digits of a number
       public static int reverse_nums(int n) {
              int reverse = 0;
              while (n != 0) {
                     int remainder = n % 10;
                     reverse = reverse * 10 + remainder;
                     n = n / 10;
              }
              return reverse;
       }

       // Function to check if a number is a palindrome
       public static boolean is_Palindrome(int n) {
              return (n == reverse_nums(n));
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();
              System.out.println("Is " + num + " a palindrome number: ");

              System.out.println(is_Palindrome(num));
              in.close();
       }
}

// UNDERSTAND the REVERSE NO Function loic here:
// Example: Reverse 1234
// reversed = 0
// Take last digit: 1234 % 10 = 4, reversed = 0 * 10 + 4 = 4
// Remove last digit: 1234 / 10 = 123
// Take last digit: 123 % 10 = 3, reversed = 4 * 10 + 3 = 43
// Remove last digit: 123 / 10 = 12
// Take last digit: 12 % 10 = 2, reversed = 43 * 10 + 2 = 432
// Remove last digit: 12 / 10 = 1
// Take last digit: 1 % 10 = 1, reversed = 432 * 10 + 1 = 4321
// Remove last digit: 1 / 10 = 0 (Stop here)




// Solution 2: Using array or long method

/* import java.util.Scanner;

public class CheckPalindromeNumber {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int num = in.nextInt();
              int num2 = num;
              System.out.println("Is " + num + " a palindrome number: ");

              // calculating the number of digits to intialize the array with size
              int i = 0;
              while (num != 0) {
                     num = num / 10;
                     i++;
              }

              // Intialize the array with size
              int[] array = new int[i];

              // Storing the digits of number in array but it is in reverse order
              int j = 0;
              while (num2 != 0) {
                     array[j++] = num2 % 10;
                     num2 = num2 / 10;

              }

              // checking array elements using two pointers by travling front to back
              int l = 0;
              --j;
              while (l < j) {
                     if (array[l] == array[j]) {
                            l++;
                            j--;
                     }
              }

              if (l >= j) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
              in.close();
       }
} */
