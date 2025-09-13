// 7. Write a Java program to create a class called Student with private instance variables student_id, student_name, and grades. Provide public getter and setter methods to access and modify the student_id and student_name variables. However, provide a method called addGrade() that allows adding a grade to the grades variable while performing additional validation.

class Student {
       private String studentId;
       private String studentName;
       private String studentGrade;

       public void setName(String studentName) {
              this.studentName = studentName;
       }

       public void setId(String studentId) {
              this.studentId = studentId;
       }

       public String getName() {
              return studentName;
       }

       public String getId() {
              return studentId;
       }

       public String addGrade(String grade) {
              studentGrade = grade;
              return grade;
       }
}

public class Seventh {
       public static void main(String[] args) {
              Student student = new Student();
              student.setId("ABC123");
              student.setName("Vijay");

              System.out.println("Student Name: " + student.getName());
              System.out.println("Student Id: " + student.getId());
              System.out.println("Student Grade: " + student.addGrade("A+"));
       }
}
