// Write a Java program to convert a Roman number to an integer number.
// Difficulty :  Medium

import java.util.Scanner;

public class RomanToIntegerConversion {
    public static int romanToInt(String s) {
        int total = 0;
        int prevValue = 0;

        // Step 1: Traverse the string from right to left
        for (int i = s.length() - 1; i >= 0; i--) {
            int currentValue = getRomanValue(s.charAt(i));

            // Step 2: Apply subtraction rule
            if (currentValue < prevValue) {
                total -= currentValue;
            } else {
                total += currentValue;
            }

            prevValue = currentValue; // Update the previous value
        }
        return total;
    }

    // Step 3: Method to return integer values for Roman numerals
    public static int getRomanValue(char ch) {
        if (ch == 'I')
            return 1;
        if (ch == 'V')
            return 5;
        if (ch == 'X')
            return 10;
        if (ch == 'L')
            return 50;
        if (ch == 'C')
            return 100;
        if (ch == 'D')
            return 500;
        if (ch == 'M')
            return 1000;
        return 0; // Invalid character (should not occur in correct input)
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a Roman numeral: ");
        String roman = in.nextLine().toUpperCase(); // Convert input to uppercase for consistency

        int result = romanToInt(roman);
        System.out.println("Integer value: " + result);

        in.close();
    }
}
