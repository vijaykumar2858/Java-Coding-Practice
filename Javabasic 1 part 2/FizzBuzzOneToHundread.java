// Write a Java program that iterates integers from 1 to 100. For multiples of three print "Fizz" instead of the number and print "Buzz" for five. When the number is divided by three and five, print "fizz buzz".

public class FizzBuzzOneToHundread {
       public static void main(String[] args) {

              for (int i = 1; i <= 100; i++) {
                     if (i % 3 == 0 && i % 5 == 0) {
                            System.out.println(i + " : fizz buzz");
                     }
                     else if (i % 3 == 0) {
                            System.out.println(i + " : fizz");
                     }
                     else if (i % 5 == 0) {
                            System.out.println(i + " : buzz");
                     }
              }
       }
}
