// 1. Write a Java program to create a base class Animal (Animal Family) with a method called Sound(). Create two subclasses Bird and Cat. Override the Sound() method in each subclass to make a specific sound for each animal.

class Animal {
       public void sound() {
              System.out.println("Animal makes sound");
       }
}

class Bird extends Animal {
       public void sound() {
              System.out.println("The Birds chirps");
       }
}

class Cat extends Animal {
       public void sound() {
              System.out.println("The Cat meow");
       }
}

public class One {
       public static void main(String[] args) {
              Animal animal = new Animal();
              Bird bird = new Bird();
              Cat cat = new Cat();
              animal.sound();
              bird.sound();
              cat.sound();

       }
}