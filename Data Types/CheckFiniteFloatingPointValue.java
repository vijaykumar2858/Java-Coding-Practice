// Write a Java program to test whether a given double/float value is a finite floating-point value or not.

import java.util.Scanner;

public class CheckFiniteFloatingPointValue {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        // Taking double input from the user
        System.out.print("Enter a double value: ");
        double dValue = in.nextDouble();

        // Taking float input from the user
        System.out.print("Enter a float value: ");
        float fValue = in.nextFloat();

        // Checking if the values are finite
        boolean isDoubleFinite = Double.isFinite(dValue);
        boolean isFloatFinite = Float.isFinite(fValue);

        // Printing the results
        System.out.println("Is the double value finite? " + isDoubleFinite);
        System.out.println("Is the float value finite? " + isFloatFinite);

        in.close();
    }
}
