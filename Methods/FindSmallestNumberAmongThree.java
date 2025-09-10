// Write a Java method to find the smallest number among three numbers.

import java.util.Scanner;

public class FindSmallestNumberAmongThree {

       public static void smallest_number(int n1, int n2, int n3) {
              if (n1 <= n2 && n1 <= n3) {
                     System.out.println("The smallest number is " + n1);
              } else if (n2 <= n1 && n2 <= n3) {
                     System.out.println("The smallest number is " + n2);
              } else {
                     System.out.println("The smallest number is " + n3);
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the first number: ");
              int num1 = in.nextInt();
              System.out.println("Enter the second number: ");
              int num2 = in.nextInt();
              System.out.println("Enter the third number: ");
              int num3 = in.nextInt();

              smallest_number(num1, num2, num3);

              in.close();
       }
}
