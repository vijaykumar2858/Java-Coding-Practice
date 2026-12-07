// 3. Write a Java program to create an interface Flyable with a method called fly_obj(). Create three classes Spacecraft, Airplane, and Helicopter that implement the Flyable interface. Implement the fly_obj() method for each of the three classes.

interface Flyable {
       void flyObject();
}

class Spacecraft implements Flyable {
       public void flyObject() {
              System.out.println("Spacecraft is flying.");
       }
}

class Airplane implements Flyable {
       public void flyObject() {
              System.out.println("Airplane is flying.");
       }
}

class Helicopter implements Flyable {
       public void flyObject() {
              System.out.println("Helicopter is flying.");
       }
}

public class Three {
       public static void main(String[] args) {
              Spacecraft spacecraft = new Spacecraft();
              Airplane airplane = new Airplane();
              Helicopter helicopter = new Helicopter();

              spacecraft.flyObject();
              airplane.flyObject();
              helicopter.flyObject();
       }
}
