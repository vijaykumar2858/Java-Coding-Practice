// 10. Write a Java program that creates a class hierarchy for employees of a company. The base class should be Employee, with subclasses Manager, Developer, and Programmer. Each subclass should have properties such as name, address, salary, and job title. Implement methods for calculating bonuses, generating performance reports, and managing projects.

abstract class Employee {
       private String name;
       private String address;
       private int salary;
       private String jobTitle;

       // Constructor
       public Employee(String name, String address, int salary, String jobTitle) {
              this.name = name;
              this.address = address;
              this.salary = salary;
              this.jobTitle = jobTitle;
       }

       // Abstract methods (must be implemented by subclasses)
       public abstract double calculateBonuses();

       public abstract String genratePerformanceReport();

       public abstract String manageProjects();

       // Common method for all Employee
       public void displayInfo() {
              System.out.println("Name:" + name + ",  " + "Address:" + address + ",  " + "Salary:" + salary + ",  "
                            + "JobTitle:" + jobTitle);
       }
}

// Subclass Manager
class Manager extends Employee {
       private int salary;

       public Manager(String name, String address, int salary, String jobTitle) {
              super(name, address, salary, jobTitle);
              this.salary = salary;
       }

       public double calculateBonuses() {
              return 0.2 * salary; // Manager → higher bonus percentage (say 20% of salary).
       }

       public String genratePerformanceReport() {
              return "Provides valuable support to team members when needed.";
       }

       public String manageProjects() {
              return "Tracking progress and updating project status regularly.";
       }

}

// Subclass Developer
class Developer extends Employee {
       private int salary;

       public Developer(String name, String address, int salary, String jobTitle) {
              super(name, address, salary, jobTitle);
              this.salary = salary;
       }

       public double calculateBonuses() {
              return 0.15 * salary; // Developer → medium bonus percentage (say 15%)
       }

       public String genratePerformanceReport() {
              return "Consistently meets deadlines and delivers quality work.";
       }

       public String manageProjects() {
              return "Monitoring project timelines and ensuring deadlines are met.";
       }
}

// Subclass Programmer
class Programmer extends Employee {
       private int salary;

       public Programmer(String name, String address, int salary, String jobTitle) {
              super(name, address, salary, jobTitle);
              this.salary = salary;
 
       }

       public double calculateBonuses() {
              return 0.1 * salary; // Programmer → lower bonus percentage (say 10%).
       }

       public String genratePerformanceReport() {
              return "Demonstrates strong problem-solving and analytical skills.";
       }

       public String manageProjects() {
              return "Ensuring quality standards are maintained throughout the project.";
       }
}

// Main class
public class tenth {
       public static void main(String[] args) {
              Manager m1 = new Manager("Vijay", "Bahadurgarh", 50000, "Finance Mangement");
              Developer d1 = new Developer("Nitish", "Himachal", 40000, "Web Developer");
              Programmer p1 = new Programmer("Fazal", "Noida", 30000, "Sales Executive");

              m1.displayInfo();
              System.out.println("Manager bonus is: " + m1.calculateBonuses());
              System.out.println("Manager report is: " + m1.genratePerformanceReport());
              System.out.println("Manager project management is: " + m1.manageProjects());
              System.out.println();

              d1.displayInfo();
              System.out.println("Developer bonus is: " + d1.calculateBonuses());
              System.out.println("Developer report is: " + d1.genratePerformanceReport());
              System.out.println("Developer project management is: " + d1.manageProjects());
              System.out.println();

              p1.displayInfo();
              System.out.println("Prorammer bonus is: " + p1.calculateBonuses());
              System.out.println("Programmer report is: " + p1.genratePerformanceReport());
              System.out.println("Programmer project management is: " + p1.manageProjects());

       }
}
