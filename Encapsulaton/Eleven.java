// 11. Write a Java program to create a class called House with private instance variables address, numberOfRooms, and area. Provide public getter and setter methods to access and modify these variables. Add a method called calculatePrice() that returns the price of the house based on its area and a price per square meter.

class House {
       private String address;
       private int numberOfRooms;
       private double area;

       public void setAddress(String address) {
              this.address = address;
       }

       public void setNumberOfRooms(int numberOfRooms) {
              this.numberOfRooms = numberOfRooms;
       }

       public void setArea(double area) {
              this.area = area;
       }

       public String getAddress() {
              return address;
       }

       public int getNumberOfRooms() {
              return numberOfRooms;
       }

       public double getArea() {
              return area;
       }

       public double calculatePrice(double pricePerSquareMeter) {
              return area * pricePerSquareMeter;
       }

}

public class Eleven {
       public static void main(String[] args) {
              House house = new House();
              house.setAddress("Cheeka Road, Kaithal");
              house.setArea(362);
              house.setNumberOfRooms(10);

              System.out.println("House Address: " + house.getAddress());
              System.out.println("House Area: " + house.getArea() + " sq meters");
              System.out.println("House- No. of rooms : " + house.getNumberOfRooms());
              System.out.println("House Price: " + house.calculatePrice(100));
       }
}
