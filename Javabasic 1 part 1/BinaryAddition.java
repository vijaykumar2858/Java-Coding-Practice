// Write a Java program to add two binary numbers. 
// dificulty:Medium
import java.util.Scanner;

public class BinaryAddition {
       public static void main(String[] args) {

              // Taking Input
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter 1st binary number: ");
              int binary1 = sc.nextInt();
              System.out.println("Enter 2nd binary number: ");
              int binary2 = sc.nextInt();

              int i = 0; // index to track the position of digits of sum 
              int remainder = 0;
              int[] sum = new int[20]; // Array to Store the sum of corresponding digits of binary numbers

              while (binary1 != 0 || binary2 != 0) {
                     sum[i++] = ((binary1 % 10 + binary2 % 10 + remainder) % 2);
                     remainder = ((binary1 % 10 + binary2 % 10 + remainder) / 2);
                     binary1 = binary1 / 10;
                     binary2 = binary2 / 10;
              }
              
              if (remainder == 1) {
                     sum[i] = remainder;
              }

              System.out.println("The addition of two binary numbers are:");
              while (i >= 0) {
                     System.out.print(sum[i]);
                     i--;
              }

              sc.close();
       }
}
