// 4. Write a Java program to create an abstract class Animal with abstract methods eat() and sleep(). Create subclasses Lion, Tiger, and Deer that extend the Animal class and implement the eat() and sleep() methods differently based on their specific behavior.

abstract class Animal {
       public abstract void eat();

       public abstract void sleep();
}

class Lion extends Animal {
       public void eat() {
              System.out.println("Lion Eats mostly at night");
       }

       public void sleep() {
              System.out.println("Lion Sleeps up to 16-20 hours/day");
       }
}

class Tiger extends Animal {
       public void eat() {
              System.out.println("Tiger Eats in large sittings");
       }

       public void sleep() {
              System.out.println("Tiger Sleeps up to 16-18 hours/day");
       }
}

class Deer extends Animal {
       public void eat() {
              System.out.println("Deer Eats mostly at dawn and dusk");
       }

       public void sleep() {
              System.out.println("Deer Sleeps up to 3-4 hours/day in short naps");
       }
}

public class Fourth {
       public static void main(String[] args) {
              Lion lion = new Lion();
              Tiger tiger = new Tiger();
              Deer deer = new Deer();

              lion.eat();
              lion.sleep();
              System.out.println();

              tiger.eat();
              tiger.sleep();
              System.out.println();
              
              deer.eat();
              deer.sleep();
       }
}
