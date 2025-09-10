// Anonymous Class Implementing Abstract Class: Write a Java program to create an abstract class called Animal with an abstract method makeSound(). In the main method, create an anonymous class that extends Animal and override the makeSound() method to print "Meow" for a cat. Call the makeSound() method.

abstract class animal {
       abstract void makeSound();
}

public class Main {
       public static void main(String[] args) {
              class anonymous extends animal {
                     public void makeSound() {
                            System.out.println("Cat's sound is: Meow");
                     }
              }
              animal obj = new anonymous();
              obj.makeSound();
       }
}
