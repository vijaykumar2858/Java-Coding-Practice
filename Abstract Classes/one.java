// 1. Write a Java program to create an abstract class Animal with an abstract method called sound(). Create subclasses Lion and Tiger that extend the Animal class and implement the sound() method to make a specific sound for each animal.

abstract class Animal {
       public abstract void sound();
}

class Lion extends Animal {
       public void sound() {
              System.out.println("Lion roaring! ");
       }

}

class Tiger extends Animal {
       public void sound() {
              System.out.println("Tiger growls! ");
       }

}

public class one {
       public static void main(String[] args) {
              Lion lion = new Lion();
              Tiger tiger = new Tiger();

              lion.sound();
              tiger.sound();
       }
}
