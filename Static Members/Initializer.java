// Static Block : Write a Java program to create a class called "Initializer" with a static block that initializes a static variable 'initialValue' to 1000. Print the value of 'initialValue' before and after creating an instance of "Initializer".

public class Initializer {
       private static int initialValue;

       static {
              initialValue = 1000;
       }

       public static void main(String[] args) {
              System.out.println("Before instance created: " + Initializer.initialValue); // before instance created 
              Initializer obj = new Initializer();
              System.out.println("After instance created: " + Initializer.initialValue); // after instance created
       }
}
