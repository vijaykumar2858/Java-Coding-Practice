// 6. Write a Java program to create a class called "Employee" with a name, job title, and salary attributes, and methods to calculate and update salary.

class Employee {
       private String name, jobTitle;
       private double salary;

       public Employee(String name, String jobTitle, double salary) {
              this.name = name;
              this.jobTitle = jobTitle;
              this.salary = salary;
       }

       public String getName() {
              return name;
       }

       public void setName(String name) {
              this.name = name;
       }

       public String getJobTitle() {
              return jobTitle;
       }

       public void setJobTitle(String jobTitle) {
              this.jobTitle = jobTitle;
       }

       public double getSalary() {
              return salary;
       }

       public void setSalary(double salary) {
              this.salary = salary;
       }

       // public double calculateSalary() {

       // }

       public double updateSalary(double percentage) {
              salary = salary + (salary * (percentage / 100));
              return salary;
       }
}

public class Sixth {
       public static void main(String[] args) {
              Employee employee = new Employee("Vijay", "Manager", 50000);
              System.out.println("Employee Details: ");
              System.out.println("Name: " + employee.getName());
              System.out.println("Job Title: " + employee.getJobTitle());
              System.out.println("Salary: " + employee.getSalary());
              System.err.println();

              System.out.println("After raising salary: ");
              System.out.println("Name: " + employee.getName());
              System.out.println("Job Title: " + employee.getJobTitle());
              System.out.println("Salary: " + employee.updateSalary(8));

       }
}
