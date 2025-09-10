// Write a Java program to compute the area of a polygon.
// Area of a polygon = (n*s^2)/(4*tan(π/n)) where n is n-sided polygon and s is the length of a side

import java.util.Scanner;

public class PolygonArea {

       public static double polygon_area(int num, double length) {
              return (num * length * length) / (4 * Math.tan(Math.PI / num));
       }

       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the number of sides: ");
              int num = sc.nextInt();
              System.out.println("Enter the lenght of the side: ");
              double length = sc.nextInt();

              System.out.println("The area of the polygon is: " + polygon_area(num, length));
              sc.close();
       }
}
