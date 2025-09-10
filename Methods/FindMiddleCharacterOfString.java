import java.util.Scanner;

// Write a Java method to display the middle character of a string.
// Note: a) If the length of the string is odd there will be two middle characters.
//       b) If the length of the string is even there will be one middle character.

public class FindMiddleCharacterOfString {

       public static void middle_character_string(String s) {
              int length = s.length();
              if (length % 2 != 0) {
                     System.out.println("The middle character of string is " + s.charAt(length / 2));
              } else {
                     System.out.println("The middle character of string is " + s.charAt((length - 1) / 2)
                                   + s.charAt((length / 2)));
              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = in.nextLine();

              middle_character_string(str);
              in.close();
       }
}
