// Write a Java program to generate and show all Kaprekar numbers less than 1000.
// Kaprekar numbers: a positive integer that can be split into two parts that add up to the original number when squared. For example, 45 is a Kaprekar number because 45^2 = 2025, and 20 + 25 = 45. 

public class KaprekarNumbers {
       public static void main(String[] args) {
              int count = 0;
              for (int i = 1; i <= 1000; i++) {
                     int num = i * i;
                     int digit = 0;

                     // count digits of number
                     while (num != 0) {
                            num = num / 10;
                            digit++;
                     }
                     num = i * i; // Because in while loop num becomes zero.

                     if (digit % 2 == 0) {
                            digit = (int) Math.pow(10, (digit / 2));
                     } else {
                            digit = (int) Math.pow(10, ((digit + 1) / 2));
                     }
                     if (i == (num / digit) + (num % digit)) {
                            System.out.println(i + "\t" + (i * i) + "\t  " + (num / digit) + "+" + (num % digit));
                            count++;
                     }
              }
              System.out.println(count + " Kaprekar numbers");
       }
}
