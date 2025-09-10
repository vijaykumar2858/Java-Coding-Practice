// Write a Java program to add two numbers without arithmetic operators.
// Given x = 10 and y = 12; result = 22

// Solution 1: Using increament/decreament operator

/* public class AddWithoutOperators {
       public static void main(String[] args) {
              int x = 18;
              int y = 17;

              while (y != 0) {
                     x++;
                     y--;
              }
              System.out.println(x);
       }
} */

// Solution 1: Using XOR(sum), AND(carry), left sift(<<)(to add the carry 1 at next position)

import java.util.Scanner;

public class AddWithoutOperators {
    public static int add(int x, int y) {
        while (y != 0) {
            int carry = x & y; // Carry is AND of x and y
            x = x ^ y; // Sum of x and y without carry
            y = carry << 1; // Carry shifted left by 1 to add in next position and carry stored in y
        }
        return x;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter the first number: ");
        int x = in.nextInt();
        System.out.println("Enter the Second number: ");
        int y = in.nextInt();

        int result = add(x, y);
        System.out.println("Sum: " + result);

        in.close();
    }
}
