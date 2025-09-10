// Parameterized Constructor: Write a Java program to create a class called Dog with instance variables name and color. Implement a parameterized constructor that takes name and color as parameters and initializes the instance variables. Print the values of the variables.

public class dog {
       private String name;
       private String color;

       public dog(String name, String color) {
              this.name = name;
              this.color = color;
       }

       public String getName() {
              return name;
       }

       public String getColor() {
              return color;
       }

       public static void main(String[] args) {
              dog myDog = new dog("Moti", "Black");
              System.out.println("Dog's Name: " + myDog.getName());
              System.out.println("Dog's Color: " + myDog.getColor());
       }
}
