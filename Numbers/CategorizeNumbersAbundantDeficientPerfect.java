// Write a Java program that categorizes integers between 1 and 10,000 as Abundant, Deficient, and Perfect.

// 1.Abundant: a number for which the sum of its proper divisors is greater than the number itself. Example : 12, 18, 20, 24, 30, 36, 40, 42, 48, 54, 56, 60, 66, 70, 72, 78, 80, 84, 88, 90, 96, 100, 102,…

// 2.Deficient: a number for which sum of divisor is less than the number. Example : 1, 2, 3, 4, 5, 7, 8, 9, 10, 11, 13, 14, 15, 16, 17, 19, 21, 22, 23, 25, 26, 27, 29, 31, 32, 33, …….

// 3.Perfect: a perfect number is a positive integer that is equal to the sum of its proper positive divisors excluding itself. The first perfect number is 6. Its proper divisors are 1, 2, and 3, and 1 + 2 + 3 = 6.

import java.util.Scanner;

public class CategorizeNumbersAbundantDeficientPerfect {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Number Counting [(integers) between 1 to 10,000]:");

              int countAbundant = 0, countDeficient = 0, countPerfect = 0;

              for (int i = 1; i <= 10000; i++) {
                     int sum = 0;
                     for (int j = 1; j <= i / 2; j++) {
                            if (i % j == 0) {
                                   sum += j;
                            }
                     }
                     if (sum > i) {
                            countAbundant++;
                     } else if (sum < i) {
                            countDeficient++;
                     } else {
                            countPerfect++;
                     }
              }
              System.out.println("Deficient number: " + countDeficient);
              System.out.println("Perfect number: " + countPerfect);
              System.out.println("Abundant number: " + countAbundant);

              in.close();
       }
}
