// 29. Write a Java program to create a class called "Pet" with attributes for name, species, and age. Create subclasses "Dog" and "Bird" that add specific attributes like favorite toy for dogs and wing span for birds. Implement methods to display pet details and calculate the pet's age in human years.

class Pet {
       private String name;
       private double age;
       private String species;

       public double getAge() {
              return age;
       }

       public Pet(String name, String species, int age) {
              this.name = name;
              this.age = age;
              this.species = species;
       }

       public void displayDetails() {
              System.out.println("Pet name: " + name);
              System.out.println("Pet age: " + age);
              System.out.println("Pet species: " + species);
       }

}

class Dog extends Pet {
       private String favouriteToy;

       public Dog(String name, String species, int age, String favouriteToy) {
              super(name, species, age);
              this.favouriteToy = favouriteToy;
       }

       public void displayDetails() {
              System.out.println("Dog details: ");
              super.displayDetails();
              System.out.println("Dog favourite Toy: " + favouriteToy);
       }

       public void calculateDogAge() {
              double human_age = 16 * Math.log(getAge()) + 31;
              System.out.println("Dog age in human years: " + human_age+" years");
       }
}

class Bird extends Pet {
       private int wingSpan; // width of wings

       public Bird(String name, String species, int age, int wingSpan) {
              super(name, species, age);
              this.wingSpan = wingSpan;
       }

       public void displayDetails() {
              System.out.println("Bird details: ");
              super.displayDetails();
              System.out.println("Bird wingspan: " + wingSpan + " cm");
       }

       public void calculateBirdAge() {
              // 1 bird year would approximately be equivalent to 5.3 human years
              double human_age = 5.3 * getAge();
              System.out.println("Bird age in human years: " + human_age+" years");
       }
}

public class TwentyNine {
       public static void main(String[] args) {
              Dog dog = new Dog("Billu", "Labradors", 10, "Ball");
              dog.displayDetails();
              dog.calculateDogAge();
              System.out.println();

              Bird bird = new Bird("Chiku", "Common Raven", 12, 150);
              bird.displayDetails();
              bird.calculateBirdAge();
       }
}
