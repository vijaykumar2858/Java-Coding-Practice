// 4. Write a Java program to create a class called Employee with methods called work() and getSalary(). Create a subclass called HRManager that overrides the work() method and adds a new method called addEmployee().

class Employee {
       public void work() {
              System.out.println("Work is going on");
       }

       public void getSalary() {
              System.out.println("The Employees gets their salary");
       }
}

class HRManager extends Employee {
       public void work() {
              System.out.println("Work is done");
       }

       public void addEmployee() {
              System.out.println("A new employee joins the company");
       }
}

public class fourth {
       public static void main(String[] args) {
              Employee myEmployee = new Employee();
              HRManager myHrManager = new HRManager();

              myEmployee.work();
              myEmployee.getSalary();
              myHrManager.work();
              myHrManager.addEmployee();
       }
}
