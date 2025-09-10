// Static Variables: Write a Java program to create a class called "Counter" with a static variable count. Implement a constructor that increments count every time an object is created. Print the value of count after creating several objects.

public class counter {

       private static int count = 0;

       public counter() {
              count++;
       }

       public static void main(String[] args) {
              counter obj1 = new counter();
              counter obj2 = new counter();
              counter obj3 = new counter();
              counter obj4 = new counter();

              System.out.println("Total object created: " + obj4.count);
       }
}
