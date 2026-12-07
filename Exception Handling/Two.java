// 2. Write a Java program to create a method that takes an integer as a parameter and throws an exception if the number is odd.

public class Two {

       public static void checkEven(int num) throws Exception {
              if (num % 2 != 0) {
                     Exception e = new Exception("Number is odd!");
                     throw e;
              } else {
                     System.out.println("You entered an even number.");
              }
       }

       public static void main(String[] args) {
              try {
                     checkEven(2); // Works fine
                     checkEven(5); // Will throw exception
              } catch (Exception e) {
                     System.out.println("Error: " + e.getMessage());
              }
       }
}
