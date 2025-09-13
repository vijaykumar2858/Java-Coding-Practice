// 2. Write a Java program to create an abstract class Shape with abstract methods calculateArea() and calculatePerimeter(). Create subclasses Circle and Triangle that extend the Shape class and implement the respective methods to calculate the area and perimeter of each shape.

abstract class Shape {
       public abstract double calculateArea();

       public abstract double calculatePerimeter();
}

class Circle extends Shape {
       private double radius;

       public Circle(double radius) {
              this.radius = radius;
       }

       public double calculateArea() {
              return Math.PI * radius * radius;
       }

       public double calculatePerimeter() {
              return 2 * Math.PI * radius;
       }
}

class Triangle extends Shape {
       private int x, y, z;

       public Triangle(int x, int y, int z) {
              this.x = x;
              this.y = y;
              this.z = z;
       }

       public double calculatePerimeter() {
              return x + y + z;
       }

       public double calculateArea() {
              double s = (x + y + z) / 2;
              double area = s * (s - x) * (s - y) * (s - z);
              return Math.sqrt(area);
       }
}

public class two {
       public static void main(String[] args) {
              Circle circle = new Circle(2);
              System.out.println("Perimeter of Circle is: " + circle.calculatePerimeter());
              System.out.println("Area of Circle is: " + circle.calculateArea());

              Triangle triangle = new Triangle(3, 6, 7);
              System.out.println("Perimeter of Triangle is: " + triangle.calculatePerimeter());
              System.out.println("Area of Triangle is: " + triangle.calculateArea());
       }
}
