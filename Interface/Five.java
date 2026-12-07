// 5. Write a Java program to create an interface Resizable with methods resizeWidth(int width) and resizeHeight(int height) that allow an object to be resized. Create a class Rectangle that implements the Resizable interface and implements the resize methods.

interface Resizable {
       void resizeWidth(int width);

       void resizeHeight(int height);
}

class Rectangle implements Resizable {
       public void resizeWidth(int width) {
              System.out.println("New width of Rectangle: " + width);
       }

       public void resizeHeight(int height) {
              System.out.println("New height of Rectangle: " + height);
       }
}

public class Five {
       public static void main(String[] args) {
              Rectangle rectangle = new Rectangle();
              rectangle.resizeWidth(10);
              rectangle.resizeHeight(20);
       }
}
