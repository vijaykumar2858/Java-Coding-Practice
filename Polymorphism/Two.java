// 2. Write a Java program to create a class Vehicle with a method called speedUp(). Create two subclasses Car and Bicycle. Override the speedUp() method in each subclass to increase the vehicle's speed differently.

class Vehicle {
       private int speed;

       public void speedUp() {
              speed += 10;
       }

       public int getSpeed() {
              return speed;
       }
}

class Car extends Vehicle {
       public void speedUp() {
              super.speedUp();
              System.out.println("Car speed increased by 22 units.");
       }
}

class Bicycle extends Vehicle {
       public void speedUp() {
              super.speedUp();
              System.out.println("Motorcycle speed increased by 12 units");
       }
}

public class Two {
       public static void main(String[] args) {
              Car car = new Car();
              Bicycle bicycle = new Bicycle();
              System.out.println("Car initial speed: 0");
              System.out.println("Motorcycle initial speed: 0");
              System.out.println();

              car.speedUp();
              bicycle.speedUp();
              System.out.println();

              System.out.println("Car speed after speeding up: " + car.getSpeed());
              System.out.println("Motorcycle speed after speeding up: " + bicycle.getSpeed());

       }
}
