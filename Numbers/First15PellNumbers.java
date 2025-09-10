// Write a Java program to print the first 15 numbers of the Pell series.
// Pell numbers: starts with 0 and 1, and then each Pell number is the sum of twice the previous Pell number and the Pell number before that.
// The first few terms of the sequence are : 0, 1, 2, 5, 12, 29, 70, 169, 408, 985, 2378, 5741, 13860,…

public class First15PellNumbers {

       public static void findPellNum(int n) {
              int a = 1, b = 2;
              System.out.print(a + " " + b + " ");
              for (int i = 3; i <= n; i++) {
                     int temp = b;
                     b = a + (b * 2);
                     a = temp;
                     System.out.print(b + " ");
              }
       }

       public static void main(String[] args) {
              int n = 20;
              System.out.println("The first " + n + " Pell numbers are: ");
              findPellNum(n);
       }
}
