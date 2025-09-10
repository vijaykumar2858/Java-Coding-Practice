// Write a Java program to calculate and print the average (or mean) of the stream of given numbers.

public class StreamAverageCalculation {
       public static void main(String[] args) {
              int[] array = { 10, 20, 30, 40, 50, 60, 70, 80, 90, 100 };
              
              for (int i = 0; i <= array.length - 1; i++) {
                     float avg = 0;
                     for (int j = 0; j <= i; j++) {
                            avg += array[j];
                     }
                     System.out.println("Average of " + (i + 1) + " numbers is " + (avg / (i + 1)));
              }
       }
}
