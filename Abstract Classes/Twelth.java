// 12. Write a Java program to create an abstract class GeometricShape with abstract methods area() and perimeter(). Create subclasses Triangle and Square that extend the GeometricShape class and implement the respective methods to calculate the area and perimeter of each shape.

abstract class GeometricShape {
       public abstract double area();

       public abstract double perimeter();
}

class Triangle extends GeometricShape {
       private int side1, side2, side3;

       public Triangle(int side1, int side2, int side3) {
              this.side1 = side1;
              this.side2 = side2;
              this.side3 = side3;
       }

       public double area() {
              double p = (side1 + side2 + side3) / 2;
              double area = (p * (p - side1) * (p - side2) * (p - side3));
              return Math.sqrt(area);
       }

       public double perimeter() {
              return side1 + side2 + side3;
       }
}

class Square extends GeometricShape {
       private int side;

       public Square(int side) {
              this.side = side;
       }

       public double area() {
              return side * side;
       }

       public double perimeter() {
              return side * 4;
       }
}

public class Twelth {
       public static void main(String[] args) {
              GeometricShape triangle = new Triangle(3, 6, 7);
              GeometricShape square = new Square(5);

              System.out.println("Triangle Area: " + triangle.area());
              System.out.println("Triangle perimeter: " + triangle.perimeter());
              System.out.println();

              System.out.println("Square Area: " + square.area());
              System.out.println("Square perimeter: " + square.perimeter());
       }
}
