// Write a Java program to create the first twenty Hamming numbers.
// Hamming Numbers: That numbers whose only prime factors are 2, 3 and 5.
// The first few hamming numbers are : 1, 2, 3, 4, 5, 6, 8, 9, 10, 12, 15, 16, 18, 20, 24, 25, 27, 30, 32

public class First20HammingNumbers {
       public static void main(String[] args) {
              int count = 0;
              System.out.println("The first 20 hamming numbers are: ");
              for (int num = 1; count < 20; num++) {
                     int i = num;
                     while (i > 1) {
                            if (i % 2 == 0) {
                                   i = i / 2;
                            } else if (i % 3 == 0) {
                                   i = i / 3;
                            } else if (i % 5 == 0) {
                                   i = i / 5;
                            } else {
                                   break;
                            }
                     }
                     if (i == 1) {
                            System.out.print(num + " ");
                            count++;
                     }
              }
       }
}
