// Overloading Constructors with Different Data Types: Write a Java program to create a class called Point with instance variables x and y. Implement overloaded constructors:
// 1. One constructor takes int parameters.
// 2. Another constructor takes double parameters.
// 3. Print the values of the variables for each constructor.

public class point {

       private int x;
       private int y;

       public point(int x, int y) {
              this.x = x;
              this.y = y;
       }

       public point(double x, double y) {
              this.x = (int) x;
              this.y = (int) y;
       }

       public static void main(String[] args) {
              point obj1 = new point(5, 4);

              System.out.println("Value of int x: " + obj1.x);
              System.out.println("Value of int y: " + obj1.y);

              point obj2 = new point(5.4, 4.4);

              System.out.println("Value of double x: " + obj2.x);
              System.out.println("Value of double y: " + obj2.y);
       }
}
