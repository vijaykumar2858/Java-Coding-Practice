// Write a Java program to find any number between 1 and n that can be expressed as the sum of two cubes in two (or more) different ways.

// Here are some examples of Ramanujan numbers :
// 1729 = 1^3 + 12^3 = 9^3 + 10^3
// 4104 = 2^3 + 16^3 = 9^3 + 15^3
// 13832 = 2^3 + 24^3 = 18^3 + 20^3
// 39312 = 2^3 + 34^3 = 15^3 + 33^3
// 46683 = 3^3 + 36^3 = 27^3 + 30^3
// 32832 = 4^3 + 32^3 = 18^3 + 30^3
// 40033 = 9^3 + 34^3 = 16^3 + 33^3
// 20683 = 10^3 + 27^3 = 19^3 + 24^3
// 65728 = 12^3 + 40^3 = 31^3 + 33^3
// 64232 = 17^3 + 39^3 = 26^3 + 36^3

import java.util.Scanner;

public class RamanujanNumbers {

       public static void genRamanujanNum(int n) {
              for (int x = 1; x <= n; x++) {
                     for (int i = 1; i <= n/2; i++) {
                            for (int j = 1; j <= n / 2; j++) {
                                   int result = (int) Math.pow(i, 3) + (int) Math.pow(j, 3);
                                   if (result == x) {
                                          System.err.println(x + " = " + i + "^3 + " + j + "^3");
                                   }
                            }
                     }
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int n = in.nextInt();

              genRamanujanNum(n);
              in.close();
       }
}
