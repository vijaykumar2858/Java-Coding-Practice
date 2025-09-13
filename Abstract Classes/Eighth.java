// 8. Write a Java program to create an abstract class Person with abstract methods eat() and exercise(). Create subclasses Athlete and LazyPerson that extend the Person class and implement the respective methods to describe how each person eats and exercises.

abstract class Person {
       public abstract void eat();

       public abstract void exercise();
}

class Athlete extends Person {
       public void eat() {
              System.out.println("Athlete can eats the healty, nutricious and protein rich food");
       }

       public void exercise() {
              System.out.println("Athlete must do exercises in their daily life");
       }
}

class LazyPerson extends Person {
       public void eat() {
              System.out.println("LazyPerson can eats the oily, unhealthy and fat rich food");
       }

       public void exercise() {
              System.out.println("LazyPerson rarly do any kind of exercises in their life");
       }
}

public class Eighth {
       public static void main(String[] args) {
              Person athlete = new Athlete();
              Person lazyPerson = new LazyPerson();

              athlete.eat();
              athlete.exercise();
              System.out.println();

              lazyPerson.eat();
              lazyPerson.exercise();

       }
}
