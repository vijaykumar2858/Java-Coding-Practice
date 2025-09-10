// Write a Java program to find the angle between the hour and minute hands.

import java.util.Scanner;

public class AngleBetweenClockHands {

       public static float clockAngle(float h, float m) {
              if (h == 12) {
                     h = 0;
              }
              if (m == 0) {
                     m = 0;
              }
              int angle = (int) Math.abs(((h + (m / 60)) * 30) - (m * 6));
              return angle;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter the hour: ");
              int hour = in.nextInt();
              System.out.print("Enter the minute: ");
              int min = in.nextInt();

              System.out.println("The angle between is " + clockAngle(hour, min));
              in.close();
       }
}
