// 7. Write a Java program to create a class known as Person with methods called getFirstName() and getLastName(). Create a subclass called Employee that adds a new method named getEmployeeId() and overrides the getLastName() method to include the employee's job title.

import java.util.Scanner;

class Person {
       protected String firstName;
       protected String lastName;

       public void getFirstName(String x) {
              this.firstName = x;
              System.out.println("Employee first name is: " + firstName);
       }

       public void getLastName(String y) {
              this.lastName = y;
              System.out.println("Employee last name is: " + lastName);
       }
}

class Employee extends Person {
       private String EmployeeId;
       private String jobTitle;

       public void getEmployeeId(String z) {
              this.EmployeeId = z;
              System.out.println("Employee Id is: " + EmployeeId);
       }

       public void getLastName(String p) {
              super.getLastName(p);

              Scanner in = new Scanner(System.in);
              System.out.println("Enter the job title:");
              this.jobTitle = in.nextLine();
              System.out.println("Employee job title is: " + jobTitle);
              in.close();
       }
}

public class seventh {
       public static void main(String[] args) {
              Employee e1 = new Employee();
              Employee e2 = new Employee();

              e1.getFirstName("Vijay");
              e1.getLastName("Kashyap");
              e1.getEmployeeId("ABc123");

              e2.getFirstName("Nitish");
              e2.getLastName("Sharma");
              e2.getEmployeeId("PQr789");

       }
}
