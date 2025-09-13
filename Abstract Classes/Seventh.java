// 7. Write a Java program to create an abstract class Vehicle with abstract methods startEngine() and stopEngine(). Create subclasses Car and Motorcycle that extend the Vehicle class and implement the respective methods to start and stop the engines for each vehicle type.

abstract class Vehicle {
       public abstract void startEngine();

       public abstract void stopEngine();
}

class Car extends Vehicle {
       public void startEngine() {
              System.out.println("Car --> Start Engine:-");
              System.out.println("Step 1: Insert the key or press start button in modern cars.");
              System.out.println("Step 2: The ignition system powers the starter motor.");
              System.out.println("Step 3: Starter motor turns the crankshaft, engine begins combustion.");
              System.out.println("Step 4: Engine keeps running once fuel + air + spark cycle starts.");
       }

       public void stopEngine() {
              System.out.println("Car --> Stop Engine:-");
              System.out.println("Step 1: Turn the ignition key to OFF (or press stop button).");
              System.out.println("Step 2: Electrical supply to ignition system cuts off.");
              System.out.println("Step 3: Fuel supply stops, combustion ends.");
              System.out.println("Step 4: Engine gradually comes to rest.");
       }
}

class Motorcycle extends Vehicle {
       public void startEngine() {
              System.out.println("Motocycle --> Start Engine:-");
              System.out.println("Step 1: Insert key -> turn ignition ON.");
              System.out.println("Step 2: Either kick-start (older bikes) or press self-start button.");
              System.out.println("Step 3: Starter motor or kick crank rotates engine.");
              System.out.println("Step 4: Spark plug ignites fuel-air mixture → engine starts.");
       }

       public void stopEngine() {
              System.out.println("Motorcycle --> Stop Engine:-");
              System.out.println("Step 1: Turn ignition key to OFF (or use engine kill switch).");
              System.out.println("Step 2: Ignition and fuel supply cut.");
              System.out.println("Step 3: Engine combustion stops, bike shuts down.");
              System.out.println("Step 4: Put it in stand.");
       }
}

public class Seventh {
       public static void main(String[] args) {
              Vehicle car = new Car();
              Vehicle motorcycle = new Motorcycle();
              car.startEngine();
              System.out.println();
              car.stopEngine();
              System.out.println();

              motorcycle.startEngine();
              System.out.println();
              motorcycle.stopEngine();
              System.out.println();
       }
}
