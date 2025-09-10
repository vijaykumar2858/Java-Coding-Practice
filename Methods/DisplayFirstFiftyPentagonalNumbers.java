// Write a Java method to display the first 50 pentagonal numbers.
// Formula for the n-th Pentagonal Number: (P)n = (n(3n-1))/2 
// where P_n is the n-th pentagonal number, and n is the position in the sequence.

import java.util.Scanner;

public class DisplayFirstFiftyPentagonalNumbers {

       public static void pentagonal_numbers(int n) {
              System.out.println("The first " + n + " Pentagonal numbers are: ");
              for (int i = 1; i <= n; i++) {
                     int pentaNum = (i * ((3 * i) - 1)) / 2;
                     System.out.println(pentaNum);
              }
       }

       public static void main(String[] args) {

              Scanner in = new Scanner(System.in);
              System.out.println("Enter how many first pentagonal number you want to display: ");
              int num = in.nextInt();

              pentagonal_numbers(num);

              in.close();
       }
}
