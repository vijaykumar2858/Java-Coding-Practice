// Static Final Variables : Write a Java program to create a class called Constants with a static final variable 'PI' initialized to 3.14159. Create a method to calculate the area of a circle given its radius, using the 'PI' constant. Demonstrate the method in the main method.

public class constants {

       static final double PI = 3.14159;

       public static double area(int r) {
              return (constants.PI * r * r);
       }

       public static void main(String[] args) {
              System.out.println("The area is: " + area(10));
       }
}
