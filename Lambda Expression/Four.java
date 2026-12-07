// 4. Write a Java program to implement a lambda expression to filter out even and odd numbers from a list of integers.

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

// Method 1: Using Lambda Expression

/* interface FilterNumber {
       void filter(List<Integer> list);
}

public class Four {
       public static void main(String[] args) {
              List<Integer> intList = Arrays.asList(2, 5, 7, 9, 4);
              ArrayList<Integer> EvenList = new ArrayList<>();
              ArrayList<Integer> OddList = new ArrayList<>();

              FilterNumber fNumber = list -> {
                     for (Integer i : list) {
                            if (i % 2 == 0) {
                                   EvenList.add(i);
                            } else {
                                   OddList.add(i);
                            }
                     }
                     System.out.println("Original numbers are: "+ intList);
                     System.out.println("Even numbers are: " + EvenList);
                     System.out.println("Even numbers are: " + OddList);
              };
              fNumber.filter(intList);
       }
} */

// Method 2: Using Stream

public class Four {
       public static void main(String[] args) {
              List<Integer> intList = Arrays.asList(2, 5, 7,8, 9, 4);

              // Filter even numbers
              List<Integer> evenList = intList.stream()
                            .filter(n -> n % 2 == 0)
                            .collect(Collectors.toList());

              // Filter odd numbers
              List<Integer> oddList = intList.stream()
                            .filter(n -> n % 2 != 0)
                            .collect(Collectors.toList());

              System.out.println("Original numbers are: " + intList);
              System.out.println("Even numbers are: " + evenList);
              System.out.println("Odd numbers are: " + oddList);
       }
}
