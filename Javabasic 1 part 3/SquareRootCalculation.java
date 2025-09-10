// Write a Java program to compute the square root of a given number.
// For example, let us find the square root of 25.
// 25 – 1 = 24
// 24 – 3 = 21
// 21 – 5 = 16
// 16 – 7 = 9
// 9 – 9 = 0
// Since, the subtraction is done for 5 times, hence the square root of 25 is 5.

import java.util.Scanner;

public class SquareRootCalculation {

       public static int sqrt(int num) {
              int i = 1;
              int n = 0;
              while (num >= 0 ) {
                     num = num - i;
                     i = i + 2;
                     n++;
              }
              return n-1;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the number: ");
              int num = in.nextInt();
              System.out.println("The square root of " + num + " is: "+sqrt(num));

              in.close();
       }
}
