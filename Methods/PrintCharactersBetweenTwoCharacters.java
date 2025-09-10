// Write a Java method to print characters between two characters (i.e. A to P).
// Note: Prints 20 characters per line

import java.util.Scanner;

public class PrintCharactersBetweenTwoCharacters {

       public static void print_char(char c1, char c2) {
              int start = (int) c1;
              int end = (int) c2;
              for (int i = start + 1; i < end; i++) {
                     System.out.print((char) i + " ");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the intial charcter: "); // enter (
              char ch1 = in.next().charAt(0); 
              System.out.println("Enter the final charcter: "); // enter z and see magic
              char ch2 = in.next().charAt(0);
              in.close();

              print_char(ch1, ch2);
       }
}
