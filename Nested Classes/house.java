// Local Class Accessing Local Variables: Write a Java program to create a class called House with a method calculateArea(). Inside this method, define a local class Room with a method getArea() that calculates and returns the area of the room (length * width). Instantiate the Room class and call the getArea() method from within calculateArea().

public class house {
       public void calculateArea() {
              class Room {
                     public int getArea(int length, int width) {
                            return length * width;
                     }
              }
              Room myRoom = new Room();
              System.out.println("Area of the room is: " + myRoom.getArea(10, 20));
       }

       public static void main(String[] args) {
              house myHouse = new house();
              myHouse.calculateArea();
       }
}
