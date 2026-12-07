// 6. Write a Java program to implement a lambda expression to find the average of a list of doubles.

import java.util.Iterator;

interface Average {
       void findAverage(List<Double> list);
}

public class Six {
       public static void main(String[] args) {

              Average average = list -> {
                     Iterator itr = list.Iterator();
                     while (itr.hasNext()) {
                            double i = (double) itr.next();
                             sum = sum + i;
                     }
              };
       }
}
