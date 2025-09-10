// Write a Java program to find the number of values in a given range divisible by a given value.
// For example x = 5, y=20 and p =3, find the number of integers within the range x..y and that are divisible by p i.e. { i :x ≤ i ≤ y, i mod p = 0 }

import java.util.Scanner;

public class CountDivisiblesInRange {

       public static int countDivisiblesInRange(int x, int y, int z) {
              int count = 0;
              for (int i = x; i <= y; i++) {
                     if (i % z == 0) {
                            count++;
                     }
              }
              return count;
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input the intial range: ");
              int num1 = input.nextInt();
              System.out.println("Input the final range: ");
              int num2 = input.nextInt();
              System.out.println("Input the divisor number: ");
              int num3 = input.nextInt();

              System.out.println("Number of integers within the range: "+countDivisiblesInRange(num1, num2, num3));

              input.close();
       }
}
