// Write a Java program to convert a hexadecimal value into an octal number.

import java.util.Scanner;

public class HexadecimalToOctalConverter {
       public static int hex_to_decimal(String s) {
              // Define a string containing hexadecimal digits
              String digits = "0123456789ABCDEF";
              s = s.toUpperCase(); // Convert the input string to uppercase
              int val = 0; // Initialize the decimal value to 0

              // Iterate through each character in the input string
              for (int i = 0; i < s.length(); i++) {
                     char c = s.charAt(i); // Get the current character
                     int d = digits.indexOf(c); // Find the index of the character in the digits string
                     int j = s.length() - 1 - i; // we want power of 16 LSB(0) to MSB(n) where i travel from MSB to LSB 
                     val = val + (d * (int) Math.pow(16, j)); // Update the decimal value using hexadecimal conversion
              }

              return val; // Return the decimal value
       }

       public static void main(String[] args) {
              // Taking input 
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the Hexadecimal number: ");
              String hexNum = sc.nextLine();

              // Calling function to convert Hexadecimal into decimal
              int decNum = hex_to_decimal(hexNum);

              // Converting Decimal to Octal
              int i = 0;
              int[] octNum = new int[20];

              while (decNum != 0) {
                     octNum[i++] = decNum % 8;
                     decNum = decNum / 8;
              }

              --i;

              System.out.println("The converted octal number from Hexadecimal is: ");
              while (i >= 0) {
                     System.out.print(octNum[i--]);
              }

              sc.close();
       }
}
