// 8. Write a Java program to create a class called Shape with methods called getPerimeter() and getArea(). Create a subclass called Circle that overrides the getPerimeter() and getArea() methods to calculate the area and perimeter of a circle.

import java.util.Scanner;

class Shape {
       public double getPerimeter() {
              return 0.0;
       }

       public double getArea() {
              return 0.0;
       }
}

class Circle extends Shape {
       private double r;

       public void radius(double r) {
              this.r = r;
       }

       public double getPerimeter() {
              return 2 * Math.PI * r;
       }

       public double getArea() {
              return Math.PI * r * r;
       }
}

public class eighth {
       public static void main(String[] args) {
              Circle c1 = new Circle();
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the radius: ");
              double radius = in.nextDouble();
              c1.radius(radius);

              System.out.println("The radius of circle is : " + radius);
              System.out.println("The perimeter of circle is : " + c1.getPerimeter());
              System.out.println("The area of circle is : " + c1.getArea());

              in.close();
       }
}
