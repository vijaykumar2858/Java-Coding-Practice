// Write a Java program starting with an integer n, divide it by 2 if it is even, or multiply it by 3 and add 1 if it is odd. Repeat the process until n = 1.

import java.util.Scanner;

public class CollatzConjectureSimulation {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the number: ");

              int num = input.nextInt();
              int count = 0;
              while (num != 1) {
                     if (num % 2 == 0) { // checkin num is even 
                            num = num / 2; // divide by 2 if it is even
                            count++;
                     } else {
                            num = (num * 3) + 1; // multiply it by 3 and add 1 if it is odd
                            count++;
                     }
              }

              System.out.println(num);
              System.out.println(count);
              input.close();
       }
}
