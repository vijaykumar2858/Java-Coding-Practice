// Write a Java program to convert temperature from Fahrenheit to Celsius degrees.

import java.util.Scanner;

public class ConvertFahrenheitToCelsius {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter a degree in Fahrenheit: ");
              float farh = in.nextFloat();

              float celsius = ((5 * (farh - 32)) / 9);
              System.out.printf(farh + " degree Fahrenheit is equal to " + celsius + " in Celsius ");
              in.close();
       }
}
