// Write a Java program to input and display your password.

import java.util.Scanner;

public class InputAndDisplayPassword {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Input your password: ");
              String password = input.nextLine();
              System.out.println("Your password was: " + password);

              input.close();
       }
}
