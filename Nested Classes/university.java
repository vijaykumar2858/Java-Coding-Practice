// Static Nested Class: Write a Java program to create an outer class called University with a static nested class Department. The Department class should have a method "displayInfo()" that prints the department name and the number of faculty members. Instantiate the Department class from the main method and call the "displayInfo()" method.

public class university {

       static class department {
              void displayInfo() {
                     System.out.println("Deparment Name: Applied Science ");
                     System.out.println("Number of faculty: 50 ");
              }
       }

       public static void main(String[] args) {
              department d1 = new department();
              d1.displayInfo(); // because static is a property of class rather instance Or say static things are global

       }
}
