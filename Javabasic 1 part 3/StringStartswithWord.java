// Write a Java program to check if a string starts with a specified word.

// Solution 1: without using inbuilt function

/* import java.util.Scanner;

public class StringStartswithWord {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the String: ");
              String str = input.nextLine();

              // Make array of sub-string split by space so that using for each loop we get words indiviually 
              String[] str1 = str.split(" ");

              String str2 = "hello";
              for (String s : str1) {
                     System.out.println(s);
                     if (str2.equals(s)) {
                            System.out.println("True");
                            break;
                     } else {
                            System.out.println("false");
                            break;
                     }
              }

              input.close();
       }
} */

// Solution 2: using inbuilt function (string.startsWith("Hello"))

public class StringStartswithWord {
       public static void main(String[] args) {
              // Initialize a string
              String string1 = "Hello how are you?";

              // Check if the string starts with "Hello"
              boolean startsWithHello = string1.startsWith("Hello");

              // Print the result indicating whether the string starts with "Hello"
              System.out.println(startsWithHello);
       }
}
