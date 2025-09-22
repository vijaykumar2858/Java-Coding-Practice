// 21. Write a Java program to create a class called "Vehicle" with attributes for make(company), model, and year. Create subclasses "Car" and "Truck" that add specific attributes like trunk size for cars and payload capacity for trucks. Implement a method to display vehicle details in each subclass.

class Vehicle {
       private String company;
       private String model;
       private int year;

       public Vehicle(String company, String model, int year) {
              this.company = company;
              this.model = model;
              this.year = year;
       }

       public String getCompany() {
              return company;
       }

       public String getModel() {
              return model;
       }

       public int getYear() {
              return year;
       }

       public void displayInfo() {
              System.out.println("Vehicle details: ");
              System.out.println("Company: " + getCompany());
              System.out.println("Model: " + getModel());
              System.out.println("Year: " + getYear());
       }
}

class Car extends Vehicle {
       private double trunkSize;

       public Car(String company, String model, int year, double trunkSize) {
              super(company, model, year);
              this.trunkSize = trunkSize;
       }

       public double getTrunkSize() {
              return trunkSize;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Trunksize: " + getTrunkSize() + " litre");
       }
}

class Truck extends Vehicle {
       private double payload; // Maximum weight a vehicle can carry/handle

       public Truck(String company, String model, int year, double payload) {
              super(company, model, year);
              this.payload = payload;
       }

       public double getPayload() {
              return payload;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Payload: " + getPayload() + " tons");
       }
}

public class TwentyOne {
       public static void main(String[] args) {
              Car car1 = new Car("Hyundai", "Verna", 2025, 10); // Litre
              Car car2 = new Car("Maruti", "Swift Dezire", 2024, 20);
              Truck truck1 = new Truck("Ford", "F-150", 2020, 1.5);
              // Truck truck2 = new Truck(1500);

              car1.displayInfo();
              System.out.println();
              car2.displayInfo();
              System.out.println();
              truck1.displayInfo();

       }
}
