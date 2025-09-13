// 3. Write a Java program to create a class called Rectangle with private instance variables length and width. Provide public getter and setter methods to access and modify these variables.

class Rectangle {
       private double length;
       private double width;

       public void setlength(double length) {
              this.length = length;
       }

       public void setWidth(double width) {
              this.width = width;
       }

       public double getLength() {
              return length;
       }

       public double getWidth() {
              return width;
       }
}

public class Three {
       public static void main(String[] args) {
              Rectangle rectangle = new Rectangle();
              rectangle.setlength(8);
              rectangle.setWidth(9);

              System.out.println("Length: " + rectangle.getLength());
              System.out.println("Width: " + rectangle.getWidth());
       }
}
