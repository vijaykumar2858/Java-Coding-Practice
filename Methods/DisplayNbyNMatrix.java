// Write a Java method (takes n as input) to display an n-by-n matrix.

import java.util.Scanner;

public class DisplayNbyNMatrix {

       public static void n_by_n_matrix(int n) {
              for (int i = 1; i <= n; i++) {
                     for (int j = 1; j <= n; j++) {
                            System.out.print("1 ");

                     }
                     System.out.println("");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the number: ");
              int n = in.nextInt();

              n_by_n_matrix(n);
              in.close();
       }
}
