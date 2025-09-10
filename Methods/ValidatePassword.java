// Write a Java method to check whether a string is a valid password.
// Password rules:
// A password must have at least eight characters.
// A password consists of only letters and digits.
// A password must contain at least two digits.

import java.util.Scanner;

public class ValidatePassword {

       public static void is_valid_password(String str) {

              boolean bool = false;
              int digit = 0;
              int count = 0;

              // checking condition 1
              if (str.length() >= 8) {
                     bool = true;
              }

              char[] chr = str.toCharArray();
              for (int i = 0; i <= str.length() - 1; i++) {

                     // checking condition 3
                     if (Character.isDigit(chr[i])) {
                            digit++;
                     }

                     // // checking condition 2
                     if (Character.isDigit(chr[i]) || Character.isLetter(chr[i])) {
                            count++;
                     }
              }
              if (bool == true) {
                     if (digit >= 2 && count == str.length()) {
                            System.out.println("Password is valid: " + str);
                     } else {
                            System.out.println("Not a valid password");
                     }

              } else {
                     System.out.println("Not a valid password");
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("1. A password must have at least eight characters.");
              System.out.println("2. A password consists of only letters and digits. ");
              System.out.println("3. A password must contain at least two digits");
              System.out.println("Enter the password (You are agreeing to the above Terms and Conditions.): ");
              String password = in.nextLine();

              is_valid_password(password);

              in.close();
       }
}
