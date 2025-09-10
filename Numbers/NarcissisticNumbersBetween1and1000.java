// Write a Java program to find all narcissistic numbers between 1 and 1000.
// Narcissistic number: It is a number that is the sum of its own digits each raised to the power of the number of digits.
// For example: 153 = 13 + 53 + 33

public class NarcissisticNumbersBetween1and1000 {

       public static boolean isNarcissistic(int n) {
              int num = n, sum = 0;
              int digitCount = Integer.toString(n).length();
              while (n != 0) {
                     int remain = n % 10;
                     sum += (int) Math.pow(remain, digitCount);
                     n = n / 10;
              }
              return num == sum;
       }

       public static void main(String[] args) {
              for (int i = 1; i <= 1000; i++) {
                     if (isNarcissistic(i)) {
                            System.out.println(i);
                     }
              }
       }
}
