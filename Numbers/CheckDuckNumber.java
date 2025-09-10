// Write a Java program to check whether a number is a Duck Number or not.
// Duck number:  is a number which has zeroes present in it, but there should be no zero present in the beginning of the number. For example 3210, 7056, 8430709 are all duck numbers whereas 08237, 04309 are not.

import java.util.Scanner;

public class CheckDuckNumber {

       public static boolean isDuck(String str) {
              if (str.startsWith("0")) {
                     return false;
              } else {
                     for (char c : str.toCharArray()) {
                            if (c == '0') {
                                   return true;
                            }
                     }
              }
              return false;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              String num = in.next(); // Read input as String to retain leading zeros
              // Use of String instead of int BECAUSE: When you use in.nextInt(), Java removes any leading zeros automatically. So, even if you enter 0123, Java will store it as 123 (removing the leading zero), meaning str.startsWith("0") will never be true unless the number is actually 0.

              System.out.println("The number is Duck: " + isDuck(num));

              in.close();
       }
}
