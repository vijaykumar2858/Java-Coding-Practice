// Write a Java method that checks whether all the characters in a given string are vowels (a, e,i,o,u) or not. Return true if each character in the string is a vowel, otherwise return false.

import java.util.Scanner;

public class CheckCharactersAreVowels {

       public static void check_all_vowels(String str) {
              char[] ch = str.toCharArray();
              int i = 0;
              while (i != str.length() - 1) {
                     if (ch[i] == 'a' || ch[i] == 'e' || ch[i] == 'i' || ch[i] == 'o' || ch[i] == 'u') {
                            i++;
                     } else {
                            break;
                     }
              }
              if (i == str.length() - 1) {
                     System.out.println("true");
              } else {
                     System.out.println("false");
              }

       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = in.nextLine();

              check_all_vowels(str);

              in.close();
       }
}
