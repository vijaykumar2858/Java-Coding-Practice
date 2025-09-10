// Write a Java method to count all the words in a string.

import java.util.Scanner;

public class CountWordsInString {

       public static int count_words(String str) {
              int count = 0;
              // String[] array = str.split(" ");

              // for (String s : array) {
              //        count++;
              // }
              return count;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the string: ");
              String str = in.nextLine();

              System.out.println("The no. of words are " + count_words(str));

              in.close();
       }
}
