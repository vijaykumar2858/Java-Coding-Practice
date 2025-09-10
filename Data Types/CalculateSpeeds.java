// Write a Java program to take the user for a distance (in meters) and the time taken (as three numbers: hours, minutes, seconds), and display the speed, in meters per second, kilometers per hour and miles per hour (hint: 1 mile = 1609 meters).

// HINT : Basic formula speed = distance/time;

import java.util.Scanner;

public class CalculateSpeeds {
       // convert distance into meter/second
       public static void meter_per_second(float d, float ts) {
              System.out.println("Your speed in meters/second is :" + d / ts);
       }

       // convert distance into hour/second #change seconds & meters into hours & km respectivly
       public static void km_per_hour(float d, float ts) {
              ts = ts / 3600;
              d = d / 1000;
              System.out.println("Your speed in km/hour is :" + d / ts);
       }

       // convert distance into miles/second #change seconds & meters into hours & miles respectivly
       public static void miles_per_hour(float d, float ts) {
              ts = ts / 3600;
              d = d / 1609;
              System.out.println("Your speed in miles/hour is :" + d / ts);
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter distance in meters: ");
              int distance = in.nextInt();
              System.out.println("Enter hour: ");
              int hour = in.nextInt();
              System.out.println("Enter minute: ");
              int minute = in.nextInt();
              System.out.println("Enter seconds: ");
              int seconds = in.nextInt();
              int totalSeconds = (hour * 3600) + (minute * 60) + seconds;

              meter_per_second(distance, totalSeconds);
              km_per_hour(distance, totalSeconds);
              miles_per_hour(distance, totalSeconds);

              in.close();
       }
}
