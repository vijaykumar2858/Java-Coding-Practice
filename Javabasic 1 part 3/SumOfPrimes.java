// Write a Java program to compute the sum of the first 100 prime numbers.

public class SumOfPrimes {

       public static boolean isPrime(int num) {
              int a = 0; // var for checking if condition of inside for loop is run or not 
              for (int i = 2; i <= num - 1; i++) {
                     if (num % i == 0) { // i is a factor of num ----> Non-prime
                            a = 1;
                            break;
                     }
              }
              if (a == 0) {
                     return true;
              } else {
                     return false;
              }
       }

       public static void sumOf100Primes() {
              int count = 1;// We already count '2' as the first prime number
              int sum = 2; // Start sum with 2 (the first prime)
              int num = 3; // Start checking from 3

              while (count != 100) {
                     if (isPrime(num)) {
                            count++;
                            sum += num;
                     }
                     num++;
              }

              System.out.println("The sum of first 100 prime numbers are: ");
              System.out.println(sum);
       }

       public static void main(String[] args) {
              sumOf100Primes();
       }
}
