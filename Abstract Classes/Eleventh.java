// 11. Write a Java program to create an abstract class Bird with abstract methods fly() and makeSound(). Create subclasses Eagle and Hawk that extend the Bird class and implement the respective methods to describe how each bird flies and makes a sound.

abstract class Bird {
       public abstract void fly();

       public abstract void makeSound();
}

class Eagle extends Bird {
       public void fly() {
              System.out.println("Eagle fly: Flies high with strong, steady wingbeats and glides gracefully.");
       }

       public void makeSound() {
              System.out.println("Eagle makesound: High-pitched screeching calls.");
       }
}

class Hawk extends Bird {
       public void fly() {
              System.out.println("Hawk fly: Flies with quick wingbeats mixed with short glides.");
       }

       public void makeSound() {
              System.out.println("Hawk makesound: Makes shrill, piercing kree-ee sounds.");
       }
}

public class Eleventh {
       public static void main(String[] args) {
              Bird eagle = new Eagle();
              Bird hawk = new Hawk();

              eagle.fly();
              eagle.makeSound();
              System.out.println();

              hawk.fly();
              hawk.makeSound();
       }
}
