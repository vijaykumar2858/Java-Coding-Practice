// Write Java methods to calculate triangle area.

// Answer: Area of Triangle with Three Sides (Heron’s Formula) 
// Area = squareroot of [s(s-a)(s-b)(s-c)] where s= (a+b+c)/2

import java.util.Scanner;

public class CalculateTriangleArea {

       public static boolean is_valid(double l, double m, double n) {
              if ((l + m) > n && (m + n) > l && (l + n) > m) {
                     return true;
              } else {
                     return false;
              }
       }

       public static double triangle_area(double x, double y, double z) {
              double area = 0;
              double s = (x + y + z) / 2;
              if (is_valid(x, y, z)) {
                     area = Math.sqrt(s * (s - x) * (s - y) * (s - z));
              }
              return area;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter side 1: ");
              double side1 = in.nextInt();
              System.out.println("Enter side 2: ");
              double side2 = in.nextInt();
              System.out.println("Enter side 3: ");
              double side3 = in.nextInt();

              System.out.println("The area of triangle is: " + triangle_area(side1, side2, side3));
              in.close();
       }
}
