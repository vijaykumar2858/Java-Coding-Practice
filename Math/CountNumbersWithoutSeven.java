// Write a Java program to count numbers without 7 from 1 to a given number.

import java.util.Scanner;

/* // Solution : 1
public class CountNumbersWithoutSeven {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();
              int count = 0;
              for (int i = 1; i <= num; i++) {
                     if (i == 7) {
                            continue;
                     }
                     count++;
              }
              System.out.println("Count the numbers without digit 7, from 1 to " + num + " is:" + count);
              in.close();
       }
}
 */

// Solution : 2
public class CountNumbersWithoutSeven {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Count the numbers without digit 7, from 1 to " + num + " is:" + (num - 1));
              in.close();
       }
}
