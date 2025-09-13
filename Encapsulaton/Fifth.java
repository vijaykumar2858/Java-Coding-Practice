// 5. Write a Java program to create a class called Circle with a private instance variable radius. Provide public getter and setter methods to access and modify the radius variable. However, provide two methods called calculateArea() and calculatePerimeter() that return the calculated area and perimeter based on the current radius value.

class Circle {
       private double radius;

       public void setRadius(double radius) {
              this.radius = radius;
       }

       public double getRadius() {
              return radius;
       }

       public double calculateArea() {
              return Math.PI * radius * radius;
       }

       public double calculatePerimeter() {
              return 2 * Math.PI * radius;
       }
}

public class Fifth {
       public static void main(String[] args) {
              Circle circle = new Circle();
              circle.setRadius(7);
              System.out.println("Radius: " + circle.getRadius());
              System.out.println("Area: " + circle.calculateArea());
              System.out.println("Perimeter: " + circle.calculatePerimeter());

       }
}
