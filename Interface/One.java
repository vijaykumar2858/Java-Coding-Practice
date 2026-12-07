// 1. Write a Java program to create an interface Shape with the getArea() method. Create three classes Rectangle, Circle, and Triangle that implement the Shape interface. Implement the getArea() method for each of the three classes.

interface Shape {
       void getArea();
}

class Rectangle implements Shape {
       private double length;
       private double width;

       public Rectangle(double length, double width) {
              this.length = length;
              this.width = width;
       }

       public void getArea() {
              System.out.println("Area of rectangle: " + length * width);
       }
}

class Circle implements Shape {
       private double radius;

       public Circle(double radius) {
              this.radius = radius;
       }

       public void getArea() {
              System.out.println("Area of circle: " + Math.PI * radius * radius);
       }
}

class Triangle implements Shape {
       private double base;
       private double height;

       public Triangle(double base, double height) {
              this.base = base;
              this.height = height;
       }

       public void getArea() {
              System.out.println("Area of triangle: " + 0.5 * base * height);
       }
}

public class One {
       public static void main(String[] args) {
              Rectangle rectangle = new Rectangle(10, 12);
              Circle circle = new Circle(3);
              Triangle triangle = new Triangle(4, 6);
              rectangle.getArea();
              circle.getArea();
              triangle.getArea();

       }
}
