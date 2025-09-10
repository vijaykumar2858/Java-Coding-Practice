import java.util.Scanner;

// Write a Java method to count all vowels in a string.

public class CountVowelsInString {

       public static int count_vowels(String str) {
              int count = 0;
              for (int i = 0; i <= str.length() - 1; i++) {
                     char ch = str.charAt(i);
                     if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                            count++;
                     }
              }
              return count;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = in.nextLine();

              System.out.println("The no. of vowels are " + count_vowels(str));

              in.close();
       }
}
