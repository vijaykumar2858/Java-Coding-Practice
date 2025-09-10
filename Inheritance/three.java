// 3. Write a Java program to create a class called Shape with a method called getArea(). Create a subclass called Rectangle that overrides the getArea() method to calculate the area of a rectangle.

class Shape {
       public double getArea() {
              return 0.0;
       }
}

class Rectangle extends Shape {
       private double length;
       private double breadth;

       Rectangle(double length, double breadth) {
              this.length = length;
              this.breadth = breadth;
       }

       public double getArea() {
              return length * breadth;
       }
}

public class three {
       public static void main(String[] args) {
              Shape myShape = new Shape();
              Rectangle myRectangle = new Rectangle(4.0, 5.0);
              double result = myRectangle.getArea();
              System.out.println("The area of rectangle is : " + result);
       }
}
