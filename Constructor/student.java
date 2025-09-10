// Chaining Constructors: Write a Java program to create a class called Student with instance variables studentId, studentName, and grade. Implement a default constructor and a parameterized constructor that takes all three instance variables. Use constructor chaining to initialize the variables. Print the values of the variables.

public class student {
       private int studentId;
       private String studentName;
       private String grade;

       public student() {
              this(0, "Unknown", "None"); // Constructor Chaining/Overloading
       }

       public student(int studentId, String studentName, String grade) {
              this.studentId = studentId;
              this.studentName = studentName;
              this.grade = grade;
       }

       public static void main(String[] args) {
              student std1 = new student();
              student std2 = new student(123, "Vijay", "A");
              System.out.println("Student 1 Id " + std1.studentId);
              System.out.println("Student 1 Name " + std1.studentName);
              System.out.println("Student 1 Grade " + std1.grade);

              System.out.println("Student 2 Id " + std2.studentId);
              System.out.println("Student 2 Name " + std2.studentName);
              System.out.println("Student 2 Grade " + std2.grade);
       }
}
