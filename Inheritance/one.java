// package Inheritance;
//  Write a Java program to create a class called Animal with a method called makeSound(). Create a subclass called Cat that overrides the makeSound() method to bark.

class animal {
       public void makeSound() {
              System.out.println("Animals are makes sound");
       }
}

class cat extends animal {
       public void makeSound() {
              System.out.println("Dogs are bark");
       }
}

public class one {
       public static void main(String[] args) {
              animal myAnimal = new animal();
              animal myCat = new cat();
              myAnimal.makeSound();
              myCat.makeSound();
       }
}
