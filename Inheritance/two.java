// 2. Write a Java program to create a class called Vehicle with a method called drive(). Create a subclass called Car that overrides the drive() method to print "Repairing a car".

class Vehicle {
       public void drive() {
              System.out.println("The car is okay");
       }
}

class Car extends Vehicle {
       public void drive() {
              System.out.println("Repairing a car");
       }
}

public class two {
       public static void main(String[] args) {
              Vehicle myVehicle = new Vehicle();
              Car myCar = new Car();

              myVehicle.drive();
              myCar.drive();
       }
}
