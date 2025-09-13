// 9. Write a Java program to create a vehicle class hierarchy. The base class should be Vehicle, with subclasses Truck, Car and Motorcycle. Each subclass should have properties such as make, model, year, and fuel type. Implement methods for calculating fuel efficiency, distance traveled, and maximum speed.

// #Copied from chatgpt

abstract class Vehicle {
    protected String make;
    protected String model;
    protected int year;
    protected String fuelType;

    // Constructor
    public Vehicle(String make, String model, int year, String fuelType) {
        this.make = make;
        this.model = model;
        this.year = year;
        this.fuelType = fuelType;
    }

    // Abstract methods (must be implemented by subclasses)
    public abstract double calculateFuelEfficiency(); // km/l

    public abstract int getMaxSpeed(); // km/h

    // Common method for all vehicles
    public double calculateDistanceTraveled(double speed, double time) {
        return speed * time; // distance = speed × time
    }

    public void displayInfo() {
        System.out.println(year + " " + make + " " + model + " (" + fuelType + ")");
    }
}

// Subclass Truck
class Truck extends Vehicle {
    public Truck(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    public double calculateFuelEfficiency() {
        return 6.5; // trucks usually have low mileage (km/l)
    }

    @Override
    public int getMaxSpeed() {
        return 120; // km/h
    }
}

// Subclass Car
class Car extends Vehicle {
    public Car(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    public double calculateFuelEfficiency() {
        return 15.0; // average car mileage
    }

    @Override
    public int getMaxSpeed() {
        return 180; // km/h
    }
}

// Subclass Motorcycle
class Motorcycle extends Vehicle {
    public Motorcycle(String make, String model, int year, String fuelType) {
        super(make, model, year, fuelType);
    }

    @Override
    public double calculateFuelEfficiency() {
        return 40.0; // bikes usually have high mileage
    }

    @Override
    public int getMaxSpeed() {
        return 220; // km/h
    }
}

// Main class
public class ninth {
    public static void main(String[] args) {
        Vehicle truck = new Truck("Volvo", "FH16", 2020, "Diesel");
        Vehicle car = new Car("Toyota", "Corolla", 2022, "Petrol");
        Vehicle bike = new Motorcycle("Yamaha", "R15", 2023, "Petrol");

        truck.displayInfo();
        System.out.println("Fuel Efficiency: " + truck.calculateFuelEfficiency() + " km/l");
        System.out.println("Max Speed: " + truck.getMaxSpeed() + " km/h");
        System.out
                .println("Distance traveled in 2 hours at 80 km/h: " + truck.calculateDistanceTraveled(80, 2) + " km");
        System.out.println();

        car.displayInfo();
        System.out.println("Fuel Efficiency: " + car.calculateFuelEfficiency() + " km/l");
        System.out.println("Max Speed: " + car.getMaxSpeed() + " km/h");
        System.out
                .println("Distance traveled in 3 hours at 100 km/h: " + car.calculateDistanceTraveled(100, 3) + " km");
        System.out.println();

        bike.displayInfo();
        System.out.println("Fuel Efficiency: " + bike.calculateFuelEfficiency() + " km/l");
        System.out.println("Max Speed: " + bike.getMaxSpeed() + " km/h");
        System.out.println(
                "Distance traveled in 1.5 hours at 120 km/h: " + bike.calculateDistanceTraveled(120, 1.5) + " km");
    }
}
