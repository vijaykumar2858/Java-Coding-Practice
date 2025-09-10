// Write a Java program to display the first 10 Fermat numbers.
// Fermat numbers: They are positive integers that follow the formula (F)n = 2^2^n + 1, where n is a non-negative integer. 

// Solution 1: Using Biginteger( Hard method but accuracy high)

/* import java.math.BigInteger;

 public class First10FermatNumbers {

       public static BigInteger FermatNum(BigInteger n) {
              BigInteger two = BigInteger.TWO;
              BigInteger halfResult = two.pow(n.intValue());
              BigInteger result = two.pow(halfResult.intValue()).add(BigInteger.ONE);
              return result;
       }

       public static void main(String[] args) {
              int n = 10;
              System.out.println("The first 10 feramat numbers are: ");
              for (int i = 0; i < n; i++) {
                     BigInteger num = BigInteger.valueOf(i);
                     System.out.println(FermatNum(num));
              }
       }
} */

// Solution 2: Without Biginteger( Short method but accuracy low)

public class First10FermatNumbers {
       public static void main(String args[]) {
              int n = 0;
              double result;

              while (n <= 10) {
                     result = Math.pow(2, Math.pow(2, n)) + 1;
                     n++;
                     System.out.println(result);
              }
       }
}
