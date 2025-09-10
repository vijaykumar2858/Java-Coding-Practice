// Write a Java program to swap two variables.
// Solution 1: Using temp var

/* public class SwapVariables {
       public static void main(String[] args) {
              int a=2;
              int b=3;
              int c;
              System.out.println("The value of a and b before swapping are: "+a+" and " +b);
              c=a;
              a=b;
              b=c;
              System.out.println("The value of a and b after swapping are: "+a+" and "+b);
       }
} */

// Solution 2: Using arithematic operation

public class SwapVariables {
       public static void main(String[] args) {
              int a=2;
              int b=3;
              System.out.println("The value of a and b before swapping are: "+a+" and " +b);
              a=a+b;
              b=a-b;
              a=a-b;
              System.out.println("The value of a and b after swapping are: "+a+" and "+b);
       }
}