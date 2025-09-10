// Constructor with Default Values : Write a Java program to create a class called Car with instance variables make, model, and year. Implement a parameterized constructor that initializes these variables and assigns default values if not provided. Print the values of the variables.

public class car {

       private String make;
       private String model;
       private int year;

       public car() {
              this.make = "Maruti";
              this.model = "Alto";
              this.year = 2020;
       }

       public car(String make, String model, int year) {
              this.make = make;
              this.model = model;
              this.year = year;
       }

       public static void main(String[] args) {
              // car obj = new car();
              // System.out.println("Car default make: " + obj.make);
              // System.out.println("Car default model: " + obj.model);
              // System.out.println("Car default year: " + obj.year);

              car obj1 = new car("Hyndai", "Creta", 2025);
              System.out.println("Car make: " + obj1.make);
              System.out.println("Car model: " + obj1.model);
              System.out.println("Car year: " + obj1.year);
       }
}
