// Inner Class: Write a Java program to create an outer class called Computer with an inner class Processor. The Processor class should have a method "displayDetails()" that prints the details of the processor (e.g., brand and speed). Create an instance of Processor from the Computer class and call the "displayDetails()" method.

public class computer { // outer class 

       public class processor { // inner class
              void displayDetails() {
                     System.out.println("Processor Brand is: Snapdragon ");
                     System.out.println("Processor Speed is: 3.5Ghz ");
              }
       }

       // Method to create and display Processor details
       void showProcessorDetails() {
              processor p1 = new processor();
              p1.displayDetails();
       }

       public static void main(String[] args) {
              computer c1 = new computer();
              c1.showProcessorDetails();
       }
}
