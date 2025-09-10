// Write a Java program to find and print the first 10 happy numbers.

// Happy number: Starting with any positive integer, replace the number by the sum of the squares of its digits, and repeat the process until the number equals 1, or it loops endlessly in a cycle which does not include 1.
// First 10 Happy numbers:1 7 10 13 19 23 28 31 
/* Example: 19 is a happy number
1^2 + 9^2=82
8^2 + 2^2=68
6^2 + 8^2=100
1^2 + 0^2 + 0^2=1 */

// NOTE : Cycle Detection by Checking 4: Any number that gets stuck in a cycle (e.g., 4 → 16 → 37 → 58 → 89 → 145 → 42 → 20 → 4) is not happy.

public class First10HappyNumbers {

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
              System.out.println("First 10 Happy numbers are: ");
              for (int i = 1, count = 0; count < 10; i++) {
                     if (isHappy(i)) {
                            System.out.print(i + " ");
                            count++;
                     }
              }
       }
}
