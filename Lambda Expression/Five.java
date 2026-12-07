// 5. Write a Java program to implement a lambda expression to sort a list of strings in alphabetical order.

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

interface SortStrings {
       void sortStrings(List<String> list);
}

public class Five {
       public static void main(String[] args) {
              List<String> Originallist = Arrays.asList("Vijay", "Tusar", "Abhishek", "Jasbir");

              SortStrings strings = list -> {
                     System.out.println("Original list: " + list);
                     Collections.sort(list); // Sorts in alphabetical order
                     System.out.println("Sorted list: " + list);
              };

              strings.sortStrings(Originallist);
       }
}
