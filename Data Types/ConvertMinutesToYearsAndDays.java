// Write a Java program to convert minutes into years and days.
// 1 year = 365d * 1440m = 525600 minutes || 1 day = 24h * 60m = 1440 minutes 

import java.util.Scanner;

public class ConvertMinutesToYearsAndDays {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the minutes: ");
              int minutes = in.nextInt();

              int year = 0;
              int day = 0;
              int hour = 0;

              if (minutes >= 525600) {
                     year = minutes / 525600;
                     day = (minutes % 525600) / 1440;
                     System.out.println(minutes + " is approximately " + year + " years and " + day + " days ");
              } else if (minutes < 525600) {
                     day = (minutes % 525600) / 1440;
                     hour = ((minutes % 525600) / 1440) / 60;
                     System.out.println(minutes + " is approximately " + day + " days and " + hour + " hours ");
              }
              in.close();
       }
}
