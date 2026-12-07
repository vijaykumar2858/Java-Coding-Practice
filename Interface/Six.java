// 6. Write a Java program to create an interface Drawable with a method draw() that takes no arguments and returns void. Create three classes Circle, Rectangle, and Triangle that implement the Drawable interface and override the draw() method to draw their respective shapes.

interface Drawable {
       void draw();
}

class Circle implements Drawable {
       public void draw() {
              System.out.println("Circle is Drawing....");
       }
}

class Rectangle implements Drawable {
       public void draw() {
              System.out.println("Rectangle is Drawing....");
       }
}

class Triangle implements Drawable {
       public void draw() {
              System.out.println("Triangle is Drawing....");
       }
}

public class Six {
       public static void main(String[] args) {
              Circle circle = new Circle();
              Rectangle rectangle = new Rectangle();
              Triangle triangle = new Triangle();

              circle.draw();
              rectangle.draw();
              triangle.draw();
       }
}
