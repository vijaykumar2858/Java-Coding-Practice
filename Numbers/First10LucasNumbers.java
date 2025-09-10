// Write a Java program to display the first 10 lucus numbers.
// Lucas numbers: Lucas numbers are an integer sequence, similar to the Fibonacci sequence, where each term is the sum of the two preceding terms, but starting with 2 and 1 instead of 0 and 1. 

public class First10LucasNumbers {
       public static void main(String[] args) {
              int count = 2;
              int lastnum = 2;
              int currentnum = 1;
              System.out.println("The first 10 Lucas numbers are: ");
              System.out.print(lastnum + " " + currentnum + " ");

              while (count < 10) {
                     int temp = currentnum;
                     currentnum = lastnum + currentnum;
                     lastnum = temp;
                     System.out.print(currentnum + " ");
                     count++;
              }
       }
}
