// Static Block for Complex Initialization : Write a Java program to create a class called "ComplexInitializer" with a static block that initializes multiple static variables (x, y, z) using complex logic. Print the values of these variables in the main method.

public class complexInitializer {
       private static int x, y, z;

       static {
              x = (10 * 5) / 2;
              y = (x > 10) ? x * 2 : x - 5;
              z = 30;
       }

       public static void main(String[] args) {
              System.out.println("The value of x: " + complexInitializer.x);
              System.out.println("The value of y: " + complexInitializer.y);
              System.out.println("The value of z: " + complexInitializer.z);
       }
}
