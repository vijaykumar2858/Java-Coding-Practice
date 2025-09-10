// Write a Java program to compute the body mass index (BMI).
// BMI = weight(kg) * 703 / heiht(m)^2

import java.util.Scanner;

public class ComputeBMI {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the weight in pounds: ");
              double weight = in.nextDouble();
              System.out.println("Enter the height in inches: ");
              double height = in.nextDouble();

              System.out.println("Body Mass Index is: " + ((weight * 703) / (Math.pow(height, 2))));
              in.close();
       }
}
