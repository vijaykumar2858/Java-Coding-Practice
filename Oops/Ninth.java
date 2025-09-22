// Write a Java program to create a class called "Employee" with a name, salary, and hire date attributes, and a method to calculate years of service.

import java.time.LocalDate;

// Import the Period class from the java.time package
import java.time.Period;

class Employee {
       private String name;
       private double salary;
       private LocalDate hireDate;

       public Employee(String name, double salary, LocalDate hireDate) {
              this.name = name;

              this.salary = salary;

              this.hireDate = hireDate;
       }

       public String getName() {
              return name;
       }

       public void setName(String name) {
              this.name = name;
       }

       public double getSalary() {
              return salary;
       }

       public void setSalary(double salary) {
              this.salary = salary;
       }

       public LocalDate getHireDate() {
              return hireDate;
       }

       public void setHireDate(LocalDate hireDate) {
              this.hireDate = hireDate;
       }

       // Method to calculate the years of service of the employee
       public int getYearsOfService() {
              return Period.between(hireDate, LocalDate.now()).getYears();
       }

       public void printEmployeeDetails() {
              System.out.println("\nName: " + name);

              System.out.println("Salary: " + salary);

              System.out.println("Hire Date: " + hireDate);
       }
}

public class Ninth {
       public static void main(String[] args) {

              Employee employee1 = new Employee("Roberta Petrus", 50000, LocalDate.parse("2021-04-01"));
              Employee employee2 = new Employee("Loyd Blair", 70000, LocalDate.parse("2015-04-01"));
              Employee employee3 = new Employee("Magdalena Artemon", 50000, LocalDate.parse("2011-01-15"));

              employee1.printEmployeeDetails();
              System.out.println("Years of Service: " + employee1.getYearsOfService());

              employee2.printEmployeeDetails();
              System.out.println("Years of Service: " + employee2.getYearsOfService());

              employee3.printEmployeeDetails();
              System.out.println("Years of Service: " + employee3.getYearsOfService());
       }
}
