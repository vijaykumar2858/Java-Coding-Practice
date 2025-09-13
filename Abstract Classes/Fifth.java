// 5. Write a Java program to create an abstract class Employee with abstract methods calculateSalary() and displayInfo(). Create subclasses Manager and Programmer that extend the Employee class and implement the respective methods to calculate salary and display information for each role.

// Abstract class Employee
abstract class Employee {
       protected String name;
       protected String address;
       protected String jobTitle;
       protected double baseSalary;

       // Constructor
       public Employee(String name, String address, String jobTitle, double baseSalary) {
              this.name = name;
              this.address = address;
              this.jobTitle = jobTitle;
              this.baseSalary = baseSalary;
       }

       // Abstract methods
       public abstract double calculateSalary();

       public abstract void displayInfo();
}

// Manager subclass
class Manager extends Employee {
       private double bonusPercent;
       private double commissionPercent;

       public Manager(String name, String address, String jobTitle, double baseSalary,
                     double bonusPercent, double commissionPercent) {
              super(name, address, jobTitle, baseSalary);
              this.bonusPercent = bonusPercent;
              this.commissionPercent = commissionPercent;
       }

       @Override
       public double calculateSalary() {
              return baseSalary + (baseSalary * bonusPercent / 100) + (baseSalary * commissionPercent / 100);
       }

       @Override
       public void displayInfo() {
              System.out.println("Manager: " + name + " | " + address + " | " + jobTitle);
              System.out.println("Total Salary: " + calculateSalary());
       }
}

// Programmer subclass
class Programmer extends Employee {
       private double bonusPercent;
       private double commissionPercent;

       public Programmer(String name, String address, String jobTitle, double baseSalary,
                     double bonusPercent, double commissionPercent) {
              super(name, address, jobTitle, baseSalary);
              this.bonusPercent = bonusPercent;
              this.commissionPercent = commissionPercent;
       }

       @Override
       public double calculateSalary() {
              return baseSalary + (baseSalary * bonusPercent / 100) + (baseSalary * commissionPercent / 100);
       }

       @Override
       public void displayInfo() {
              System.out.println("Programmer: " + name + " | " + address + " | " + jobTitle);
              System.out.println("Total Salary: " + calculateSalary());
       }
}

// Main class
public class Fifth {
       public static void main(String[] args) {
              Manager manager = new Manager("Vijay", "Kaithal", "Finance Manager", 50000, 20, 10);
              Programmer programmer = new Programmer("Nitish", "Bahadurgarh", "Web Developer", 40000, 10, 8);

              manager.displayInfo();
              System.out.println();
              programmer.displayInfo();
       }
}
