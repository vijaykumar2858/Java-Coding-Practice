import java.util.Scanner;

public class CheckPowerOfFour {
       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter a number: ");
              int num = input.nextInt();

              while (num > 4) {
                     num = num / 4;
              }

              if (num == 4) {
                     System.out.println("True");
              } else {
                     System.out.println("False");
              }
              input.close();
       }
}
