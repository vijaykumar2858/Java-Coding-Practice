// Constructor with Array Initialization: Write a Java program to create a class called Classroom with instance variables className and students (an array of strings). Implement a parameterized constructor that initializes these variables. Print the values of the variables.

import java.util.Arrays;

public class classroom {
       private String classname;
       private String[] students;

       public classroom(String classname, String[] students) {
              this.classname = classname;
              this.students = students;
       }

       void display() {
              System.out.print("Students: ");
              System.out.print(Arrays.toString(students));
       }

       public static void main(String[] args) {
              String[] students = { "Vijay", "Fazal", "Veer" };
              classroom obj = new classroom("Non-medical", students);

              System.out.println(obj.classname);
              obj.display();
       }
}
