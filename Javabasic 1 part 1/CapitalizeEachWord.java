// Write a Java program to capitalize the first letter of each word in a sentence.
// Dificulty : Medium

// Solution 1: without using inbuilt methods
/* import java.util.Scanner;

public class CapitalizeEachWord {

       public static void capitalizeEachWord(String str) {
              // Make array of sub-string split by space so that using for each loop we get words indiviually 
              String[] str1 = str.split(" ");

              // Initialize an empty string to store the result in uppercase
              String result = new String();

              // for each loop: it go through each word of the array indiviually & make 1st letter capital
              for (String s : str1) {
                     result += Character.toUpperCase(s.charAt(0)) + s.substring(1) + " ";
              }
              System.out.println(result);

       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a sentence: ");
              String str = input.nextLine();

              capitalizeEachWord(str); // calling function

              input.close();
       }

} */

// Solution 2: using inbuilt methods

import java.util.*;

public class CapitalizeEachWord {
       public static void main(String[] args) {
              // Create a Scanner object for user input
              Scanner in = new Scanner(System.in);
              System.out.print("Input a Sentence: ");

              // Read a sentence from the user
              String line = in.nextLine();

              // Initialize an empty string to store the result in uppercase
              String upper_case_line = "";

              // Create a Scanner to process individual words in the sentence
              Scanner lineScan = new Scanner(line);

              // Iterate through the words in the sentence
              while (lineScan.hasNext()) {
                     String word = lineScan.next();

                     // Capitalize the first letter of each word and append it to the result
                     upper_case_line += Character.toUpperCase(word.charAt(0)) + word.substring(1) + " ";
              }

              // Remove trailing space and print the result in uppercase
              System.out.println(upper_case_line.trim());

              in.close();
              lineScan.close();
       }
}

// NOTES: new Scanner(line) : creates a Scanner object to process the string stored in line. This Scanner will break the line into individual words using whitespace as a delimiter (default behavior).

// lineScan.hasNext() : checks whether there is another word (token) available in the Scanner. This ensures that we process every word in the sentence until there are no more words left.

// lineScan.next() : retrieves the next word in the string. Each time the loop runs, word gets assigned to the next word in line.