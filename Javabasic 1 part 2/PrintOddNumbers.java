// Write a Java program to print odd numbers from 1 to 99. Prints one number per line.

public class PrintOddNumbers {
       public static void main(String[] args) {
              System.out.println("The odd numbers from 1 to 99 are: ");
              for (int i = 1; i <= 99; i++) {
                     if (i % 2 != 0) {
                            System.out.println(i);
                     }
              }
       }
}
