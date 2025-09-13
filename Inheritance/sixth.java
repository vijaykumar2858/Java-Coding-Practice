// 6. Write a Java program to create a class called Animal with a method named move(). Create a subclass called Cheetah that overrides the move() method to run.

class Animal {
       public void move() {
              System.out.println("The animals are moving");
       }
}

class Cheetah extends Animal {
       public void move() {
              System.out.println("Cheetah is running");
       }
}

public class sixth {
       public static void main(String[] args) {
              Cheetah c1 = new Cheetah();
              c1.move();

              Animal a1 = new Animal();
              a1.move();
       }
}
