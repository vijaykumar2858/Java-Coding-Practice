// 8. Write a Java program to create class called "TrafficLight" with attributes for color and duration, and methods to change the color and check for red or green.

class TrafficLight {
       private String color;
       private double duration;

       public TrafficLight(String color, double duration) {
              this.color = color;
              this.duration = duration;
       }

       public String getColor() {
              return color;
       }

       public void setColor(String color) {
              this.color = color;
       }

       public double getDuration() {
              return duration;
       }

       public void setDuration(double duration) {
              this.duration = duration;
       }

       public String changeColor(String newColor) {
              color = newColor;
              return color;
       }

       public boolean checkColor(String color2) {
              if (color.equals(color2)) {
                     return true;
              }
              if (color.equals(color2)) {
                     return true;
              } else {
                     return false;
              }
       }

}

public class Eighth {
       public static void main(String[] args) {
              TrafficLight trafficLight = new TrafficLight("yellow", 5);
              System.out.println("Color: " + trafficLight.getColor() + " Duration: " + trafficLight.getDuration());
              System.out.println();

              trafficLight.changeColor("Green");
              System.out.println("After changing, the color is: " + trafficLight.getColor());
              System.out.println("Checking the color: ");
              System.out.println("Is current color green: " + trafficLight.checkColor("Green"));
              System.out.println("Is current color red: " + trafficLight.checkColor("Red"));
       }
}
