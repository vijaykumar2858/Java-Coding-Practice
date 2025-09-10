// Write a Java program to compute the distance between two points on the earth's surface. Distance between the two points [ (x1,y1) & (x2,y2)]
// d = radius * arccos(sin(x1) * sin(x2) + cos(x1) * cos(x2) * cos(y1 - y2))
// Radius of the earth r = 6371.01 Kilometers

import java.util.Scanner;

public class DistanceBetweenTwoPoints {

       public static double distance_two_points(double lat1, double long1, double lat2, double long2) {
              double radius = 6371.01; // Radius of the earth

              // Convert latitude and longitude to radians
              lat1 = Math.toRadians(lat1);
              long1 = Math.toRadians(long1);
              lat2 = Math.toRadians(lat2);
              long2 = Math.toRadians(long2);
              double d = radius * Math.acos(Math.sin(lat1) * Math.sin(lat2) + Math.cos(lat1) * Math.cos(lat2)
                            * Math.cos(long1 - long2));
              return d;
       }


       public static void main(String[] args) {
              Scanner input = new Scanner(System.in);
              System.out.println("Enter latitude of co-ordinate 1: ");
              double lat1 = input.nextDouble();
              System.out.println("Enter longitude of co-ordinate 1: ");
              double long1 = input.nextDouble();
              System.out.println("Enter latitude of co-ordinate 2: ");
              double lat2 = input.nextDouble();
              System.out.println("Enter longitude of co-ordinate 2: ");
              double long2 = input.nextDouble();

              System.out.println("The distance between two points on the earth is: "
                            + distance_two_points(lat1, long1, lat2, long2));

              input.close();
       }
}
