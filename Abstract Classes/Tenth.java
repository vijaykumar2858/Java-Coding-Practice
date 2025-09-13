// 10. Write a Java program to create an abstract class Shape2D with abstract methods draw() and resize(). Create subclasses Rectangle and Circle that extend the Shape2D class and implement the respective methods to draw and resize each shape.

abstract class Shape2D {
       public abstract void draw();

       public abstract void resize();
}

class Rectangle extends Shape2D {
       public void draw() {
              System.out.println(
                            "Rectangle draw: A rectangle is drawn by defining its length and breadth (or two opposite corners).");
       }

       public void resize() {
              System.out.println("Rectangle resize: To resize, you adjust either the length, breadth, or both.");
       }
}

class Circle extends Shape2D {
       public void draw() {
              System.out.println(
                            "Circle draw: A circle is drawn by fixing a center point and then maintaining a constant distance (radius) from that center to trace the boundary.");
       }

       public void resize() {
              System.out.println("Circle resize: To resize, you simply change the radius.");
       }
}

public class Tenth {
       public static void main(String[] args) {
              Shape2D circle = new Circle();
              Shape2D rectangle = new Rectangle();

              circle.draw();
              circle.resize();
              System.out.println();

              rectangle.draw();
              rectangle.resize();
       }
}
