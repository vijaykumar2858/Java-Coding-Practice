// 3. Write a Java program to create a method that reads a file and throws an exception if the file is not found.

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

public class Three {

       public static void readFile(String fileName) throws FileNotFoundException {
              File file = new File(fileName);
              Scanner scanner = new Scanner(file);

              // Read and process the contents of the file
              while (scanner.hasNextLine()) {
                     String line = scanner.nextLine();
                     System.out.println(line);
              }

              scanner.close();
       }

       public static void main(String[] args) {
              try {
                     readFile("One.java"); // Print the whole file
                     readFile("test1.txt"); // Print the error
              } catch (FileNotFoundException e) {
                     System.out.println("Error: " + e.getMessage());
              }
       }
}
