// 25. Write a Java program to create a class called "Building" with attributes for address, number of floors, and total area. Create subclasses "ResidentialBuilding" and "CommercialBuilding" that add specific attributes like number of apartments for residential and office space for commercial buildings. Implement a method to calculate the total rent for each subclass.

class Building {
       private String address;
       private int numFloors;
       private double area;

       public Building(String address, int numFloors, double area) {
              this.address = address;
              this.numFloors = numFloors;
              this.area = area;
       }

       public void displayInfo() {
              System.out.println("Buiding address: " + address);
              System.out.println("Buiding Floors: " + numFloors);
              System.out.println("Buiding area: " + area + "sq feet");
       }

}

class ResidentialBuilding extends Building {
       private double numApartments;

       public ResidentialBuilding(String address, int numFloors, double area, int numApartments) {
              super(address, numFloors, area);
              this.numApartments = numApartments;
       }

       public double calculateRent(double pricePerApartment) { // in Lakhs
              return numApartments * pricePerApartment;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Building Apartments: " + numApartments);
       }
}

class CommercialBuilding extends Building {
       private double officeSpace;

       public CommercialBuilding(String address, int numFloors, double area, double officeSpace) {
              super(address, numFloors, area);
              this.officeSpace = officeSpace;
       }

       public double calculateRent(double pricePerOffice) {
              return officeSpace * pricePerOffice;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Building office space: " + officeSpace + "sq feet");
       }
}

public class TwentyFive {
       public static void main(String[] args) {
              ResidentialBuilding rBuilding = new ResidentialBuilding("Sector 9-A", 5, 2000, 10);
              CommercialBuilding cBuilding = new CommercialBuilding("Sector 9-B", 10, 4000, 100);

              System.out.println("Residential Building details: ");
              rBuilding.displayInfo();
              System.out.println();
              System.out.println("Commercial Building details: ");
              cBuilding.displayInfo();
              System.out.println();

              System.out.println("Calculating rent for residential building: ");
              System.out.println(rBuilding.calculateRent(2) + " lakhs");

              System.out.println("Calculating rent for commercial building: ");
              System.out.println(cBuilding.calculateRent(0.5) + " lakhs");

       }
}
