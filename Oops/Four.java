// 4. Write a Java program to create a class called "Circle" with a radius attribute. You can access and modify this attribute. Calculate the area and circumference of the circle.

class Circle {
       private int radius;

       public Circle(int radius) {
              this.radius = radius;
       }

       public int getRadius() {
              return radius;
       }

       public void setRadius(int radius) {
              this.radius = radius;
       }

       public double calculateArea() {
              return Math.PI * radius * radius;
       }

       public double calculateCircumference() {
              return 2 * Math.PI * radius;
       }

}

public class Four {
       public static void main(String[] args) {
              Circle circle = new Circle(5);
              System.out.println("Circle Radius: " + circle.getRadius());
              System.out.println("Circle Area: " + circle.calculateArea());
              System.out.println("Circle Circumference: " + circle.calculateCircumference());
              System.out.println();

              circle.setRadius(8);
              System.out.println("Circle Radius Now: " + circle.getRadius());
              System.out.println("Circle Area Now: " + circle.calculateArea());
              System.out.println("Circle Circumference Now: " + circle.calculateCircumference());
       }
}
