// Write a Java program to generate and show the first 15 narcissistic decimal numbers.
// Narcissistic Numbers: a number that is equal to the sum of its own digits, each raised to the power of the number of digits. For example, 153 is a narcissistic number because 1^3 + 5^3 + 3^3 = 153. 

public class First15NarcissisticNumbers {

       // Function to count the number of digits in a number
       public static int countDigits(int num) {
              return String.valueOf(num).length();
       }

       // Function to check if a number is a narcissistic number
       public static boolean isNarcissistic(int num) {
              int sum = 0, digits = 0;
              int num2 = num;
              digits = countDigits(num);
              while (num != 0) {
                     int remain = num % 10;
                     sum += (int) Math.pow(remain, digits);
                     num = num / 10;
              }
              return num2 == sum;
       }

       public static void main(String[] args) {
              int count = 0, num = 0;
              System.out.println("The first 15 Narcissistic numbers are: ");

              while (count < 15) { // enter 15 here for first 15 narcissistic number
                     if (isNarcissistic(num)) {
                            System.out.print(num + " ");
                            count++;
                     }
                     num++;
              }
       }

}
