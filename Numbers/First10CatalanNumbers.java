// Write a Java program to print out the first 10 Catalan numbers by extracting them from Pascal's triangle.
// Formula for Catalan Numbers: (C)n = (2n)! / n! (n+1)!

import java.math.BigInteger;

public class First10CatalanNumbers {

       public static BigInteger fact(BigInteger n) {
              if (n.equals(BigInteger.ONE)) { // base case : where recusive function stops
                     return n;
              }
              return n.multiply(fact(n.subtract(BigInteger.ONE)));
       }

       public static BigInteger catalanNum(BigInteger n) {
              BigInteger two = BigInteger.TWO;
              BigInteger one = BigInteger.ONE;
              BigInteger catNum = fact(n.multiply(two)).divide(fact(n).multiply(fact(n.add(one))));
              return catNum;
       }

       public static void main(String[] args) {
              System.out.println("The first 10 Catalan numbers are: ");
              int number = 1;
              BigInteger eleven = BigInteger.valueOf(11);
              BigInteger num = BigInteger.valueOf(number);
              while (!num.equals(eleven)) {
                     System.out.print(catalanNum(num) + " ");
                     num = num.add(BigInteger.ONE);
              }
       }
}
