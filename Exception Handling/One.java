// 1. Write a Java program that throws an exception and catch it using a try-catch block.

public class One {
       public static void main(String[] args) {
              int num1 = 5;
              int num2 = 0;

              try {
                     int result = num1 / num2;
                     System.out.println(result);
              } catch (ArithmeticException e) {
                     System.out.println("Cannot divide the given number by zero!");
              }
       }
}
