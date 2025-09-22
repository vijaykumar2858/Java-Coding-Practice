
// 1. Write a Java program to create a class called "Person" with a name and age attribute. Create two instances of the "Person" class, set their attributes using the constructor, and print their name and age.

class Person {
       private String name;
       private int age;

       public Person(String name, int age) {
              this.name = name;
              this.age = age;
       }

       public void displayInfo() {
              System.out.println("Person name: " + name);
              System.out.println("Person age: " + age);
       }
}

public class one {
       public static void main(String[] args) {
              Person person1 = new Person("Vijay", 22);
              Person person2 = new Person("Nitish", 20);
              person1.displayInfo();
              System.out.println();
              person2.displayInfo();
       }
}
