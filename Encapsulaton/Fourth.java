// 4. Write a Java program to create a class called Employee with private instance variables employee_id, employee_name, and employee_salary. Provide public getter and setter methods to access and modify the id and name variables, but provide a getter method for the salary variable that returns a formatted string.

class Employee {
       private String employeeId;
       private String employeeName;
       private double employeeSalary;

       public void setEmployeeId(String employeeId) {
              this.employeeId = employeeId;
       }

       public void setEmployeeName(String employeeName) {
              this.employeeName = employeeName;
       }

       public void setEmployeeSalary(double employeeSalary) {
              this.employeeSalary = employeeSalary;
       }

       public String getEmployeeId() {
              return employeeId;
       }

       public String getEmployeeName() {
              return employeeName;
       }

       public String getEmployeeSalary() {
              return String.format(" %.2f", employeeSalary); // returns formatted String
       }
}

public class Fourth {
       public static void main(String[] args) {
              Employee employee = new Employee();
              employee.setEmployeeId("ABC123");
              employee.setEmployeeName("Vijay");
              employee.setEmployeeSalary(55450);

              System.out.println("Employee Id: " + employee.getEmployeeId());
              System.out.println("Employee Name: " + employee.getEmployeeName());
              System.out.printf("Employee Salary: " + employee.getEmployeeSalary());
       }
}
