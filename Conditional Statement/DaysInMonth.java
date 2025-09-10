// Write a Java program to find the number of days in a month.

import java.util.Scanner;

public class DaysInMonth {

       public static boolean is_LeapYear(int y) {
              boolean a = (y % 4) == 0;
              boolean b = (y % 100) != 0;
              boolean c = ((y % 100 == 0) && (y % 400 == 0));

              return a && (b || c);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the month number: ");
              int month = in.nextInt();
              System.out.println("Enter the year number: ");
              int year = in.nextInt();

              if (month == 2) {
                     if (is_LeapYear(year)) {
                            System.out.println("The no. of days in month 2 is 29");
                     } else {
                            System.out.println("The no. of days in month 2 is 28");
                     }
              } else if (month == 4 || month == 6 || month == 9 || month == 11) {
                     System.out.println("The no. of days in month " + month + " is 30");
              } else {
                     System.out.println("The no. of days in month " + month + " is 31");
              }

              in.close();
       }
}
