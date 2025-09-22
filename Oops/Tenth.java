// 10. Write a Java program to create a class called "Student" with a name, grade, and courses attributes, and methods to add and remove courses.

import java.util.ArrayList;

class Student {
       private String name;
       private String grade;

       // Array list declared
       private ArrayList<String> courses;

       public ArrayList<String> getCourses() {
              return courses;
       }

       public void setCourses(ArrayList<String> courses) {
              this.courses = courses;
       }

       public Student(String name, String grade) {
              this.name = name;
              this.grade = grade;
              this.courses = new ArrayList<>(); // An empty array list intialized
       }

       public String getName() {
              return name;
       }

       public void setName(String name) {
              this.name = name;
       }

       public String getGrade() {
              return grade;
       }

       public void setGrade(String grade) {
              this.grade = grade;
       }

       // Method for add course
       public void addCourses(String course) {
              courses.add(course);
       }

       // Method for remove course
       public void removeCourses(String course) {
              courses.remove(course);
       }

       public void displayInfo() {
              System.out.println("Name: " + name);
              System.out.println("Grade: " + grade);
       }
}

public class Tenth {
       public static void main(String[] args) {
              Student student1 = new Student("Vijay", "A");
              Student student2 = new Student("Nitish", "B");
              Student student3 = new Student("Fazal", "C");

              System.out.println("Student Details: ");
              student1.displayInfo();
              student2.displayInfo();
              student3.displayInfo();
              System.out.println();

              System.out.println("Adding courses for " + student1.getName());
              student1.addCourses("Btech");
              student1.addCourses("BCA");
              student1.addCourses("BSC");
              System.out.println(student1.getName() + " Courses are: " + student1.getCourses());
              System.out.println();

              System.out.println("Adding courses for " + student3.getName());
              student3.addCourses("BA");
              student3.addCourses("BBA");
              student3.addCourses("MBA");
              System.out.println(student3.getName() + " Courses are: " + student3.getCourses());
       }
}
