// Write a Java program to find the penultimate (last second ) word in a sentence.
// Example: Input a String: The quick brown fox jumps over the lazy dog.
// Penultimate word: lazy
// Dificulty : Medium

// Solution 1: without using inbuilt methods

/* import java.util.Scanner;

public class FindPenultimateWord {

       public static void findPenultimateWord(String str) {
              String result = new String(); // Empty String to store the result

              int d = 0;
              d = str.lastIndexOf(" "); // find index of last space in input string
              int i = d - 1;

              // we run loop from last space to last second space. which give us the last second word between that spaces. But it is reversed word so we have to reverse it see in forward order
              while (str.charAt(i) != ' ') {
                     result += str.charAt(i);
                     i--;
              }

              System.out.print("The Penultimate word: ");

              // run loop to see the reversed word into forward order
              for (int j = result.length() - 1; j >= 0; j--) {
                     System.out.print(result.charAt(j));
              }

       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a sentence: ");
              String str = input.nextLine();

              findPenultimateWord(str); // Calling function to find last second word 

              input.close();
       }
} */

// Solution 2: using inbuilt methods

import java.util.*;

public class FindPenultimateWord {
       public static void main(String[] args) {
              // Create a Scanner object for user input
              Scanner in = new Scanner(System.in);
              System.out.print("Input a Sentence: ");

              // Read a sentence from the user
              String line = in.nextLine();

              // Split the sentence into words using one or more spaces as the delimiter
              String[] words = line.split("[ ]+");

              // Print the penultimate word from the array
              System.out.println("Penultimate word: " + words[words.length - 2]);

              in.close();
       }
}
