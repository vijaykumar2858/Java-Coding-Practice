// 3. Write a Java program to create a base class Shape with a method called calculateArea(). Create three subclasses: Circle, Rectangle, and Triangle. Override the calculateArea() method in each subclass to calculate and return the shape's area.

class Shape {
       public double calculateArea() {
              return 0;
       }
}

class Circle extends Shape {
       private int radius;

       public Circle(int radius) {
              this.radius = radius;
       }

       public double calculateArea() {
              return Math.PI * radius * radius;
       }
}

class Rectangle extends Shape {
       private int side1, side2;

       public Rectangle(int side1, int side2) {
              this.side1 = side1;
              this.side2 = side2;
       }

       public double calculateArea() {
              return side1 * side2;
       }
}

class Triangle extends Shape {
       private int side1, side2, side3;

       public Triangle(int side1, int side2, int side3) {
              this.side1 = side1;
              this.side2 = side2;
              this.side3 = side3;
       }

       public double calculateArea() {
              double s = (side1 + side2 + side3) / 2;
              double area = s * (s - side1) * (s - side2) * (s - side3);
              return Math.sqrt(area);
       }
}

public class Three {
       public static void main(String[] args) {
              Circle circle = new Circle(28);
              Rectangle rectangle = new Rectangle(3, 6);
              Triangle triangle = new Triangle(3, 6, 7);

              System.out.println("Area of Circle: " + circle.calculateArea());
              System.out.println("Area of Rectangle: " + rectangle.calculateArea());
              System.out.println("Area of Triangle: " + triangle.calculateArea());
       }
}
