// package Methods;

// Write a Java method to create a pentagon's area.
// Area of pentagon = (n*s*s)/4*tan(360/n) where n = no. of sides and s = length of side

import java.util.Scanner;

public class CalculatePentagonArea {

       public static double pentagon_area(int n, double s) {
              double area = (n * s * s) / (4 * Math.tan(Math.PI / n));
              return area;
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.print("Input the number of sides: ");
              int n = input.nextInt();
              System.out.print("Input the side: ");
              double side = input.nextDouble();

              System.out.println("The area of pentagon is: " + pentagon_area(n, side));

              input.close();
       }
}
