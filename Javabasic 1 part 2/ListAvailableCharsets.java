// Write a Java program to list the available character sets in charset objects.

import java.nio.charset.Charset;

public class ListAvailableCharsets {
       public static void main(String[] args) {
              System.out.println("List of available character sets: ");

              // Iterate through the available character sets and print their names
              for (String str : Charset.availableCharsets().keySet()) {
                     System.out.println(str);
              }
       }
}
