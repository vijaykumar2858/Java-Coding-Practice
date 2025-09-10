//  Write a Java program to create a class called Rectangle with instance variables length and width. Implement a parameterized constructor and a copy constructor that initializes a new object using the values of an existing object. Print the values of the variables.

public class rectangle {
       private int length;
       private int width;

       public rectangle(int length, int width) {
              this.length = length;
              this.width = width;
       }

       public rectangle(rectangle obj) {
              this.length = obj.length;
              this.width = obj.width;
       }

       public static void main(String[] args) {
              rectangle obj1 = new rectangle(10, 20);

              System.out.println("Rectangle 1 Length: " + obj1.length);
              System.out.println("Rectangle 1 Width: " + obj1.width);

              rectangle obj2 = new rectangle(obj1);

              System.out.println("Rectangle 2 Length: " + obj2.length);
              System.out.println("Rectangle 2 Width: " + obj2.width);
       }
}
