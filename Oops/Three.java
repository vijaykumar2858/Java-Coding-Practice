// 3. Write a Java program to create a class called "Rectangle" with width and height attributes. Calculate the area and perimeter of the rectangle.

class Rectangle {
       private int width;
       private int height;

       public Rectangle(int width, int height) {
              this.height = height;
              this.width = width;
       }

       public double calculateArea() {
              return height * width;
       }

       public double calculatePerimeter() {
              return (2 * (height + width));
       }

}

public class Three {
       public static void main(String[] args) {
              Rectangle rectangle = new Rectangle(5, 7);
              System.out.println("Rectangle Area: " + rectangle.calculateArea());
              System.out.println("Rectangle Perimeter: " + rectangle.calculatePerimeter());
       }
}
