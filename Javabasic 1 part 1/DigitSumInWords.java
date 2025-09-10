// Write a Java program that then reads an number and calculates the sum of its digits and writes the number of each digit of the sum in English.
// Dificulty : Medium

import java.util.Scanner;

public class DigitSumInWords {

       public static void printNumber(int sum) {

              // Making String array so we can get words through index, by equating index and digit of sum
              String[] words = { "zero", "one", "two", "three", "four", "five", "six", "seven", "eight", "nine" };

              int x, y, z;
              if (sum < 10) {
                     System.out.println("In English: " + words[sum]);
              } else if (sum < 100) {
                     x = sum / 10;
                     y = sum - x * 10;
                     System.out.println("In English: " + words[x] + " " + words[y]);
              } else {
                     x = sum / 100;
                     y = (sum - x * 100) / 10;
                     z = sum - x * 100 - y * 100;
                     System.out.println("In English: " + words[x] + " " + words[y] + " " + words[z]);
              }
       }

       public static void digitSum(int num) {
              int sum = 0;

              // Counting the sum of digits of number
              while (num != 0) {
                     sum = sum + (num % 10);
                     num = num / 10;
              }
              System.out.println("The sum is: " + sum);

              printNumber(sum); // calling function which print words according to digits present in sum
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a number: ");
              int num = input.nextInt();
              System.out.println("The original number is: " + num);

              digitSum(num); // calling function which print sum of digits

              input.close();
       }
}
