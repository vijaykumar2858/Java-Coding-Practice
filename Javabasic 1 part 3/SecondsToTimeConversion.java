// Write a Java program to convert seconds to hours, minutes and seconds.

import java.util.Scanner;

public class SecondsToTimeConversion {

       public static void secondsTimeConversion(int num) {
              int second = num % 60;
              num = num / 60;
              int hour = num / 60;
              int minute = num % 60;
              System.out.println("The time is : " + hour + " : " + minute + " : " + second);
       }

       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter the seconds: ");
              int seconds = input.nextInt();

              secondsTimeConversion(seconds);

              input.close();
       }
}
