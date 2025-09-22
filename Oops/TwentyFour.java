// 24. Write a Java program to create a class called "ElectronicsProduct" with attributes for product ID, name, and price. Implement methods to apply a discount and calculate the final price. Create a subclass " WashingMachine" that adds a warranty period attribute and a method to extend the warranty.

class ElectronicsProduct {
       private String productId;
       private String name;
       private double price;

       public String getProductId() {
              return productId;
       }

       public String getName() {
              return name;
       }

       public double getPrice() {
              return price;
       }

       public ElectronicsProduct(String productId, String name, double price) {
              this.name = name;
              this.price = price;
              this.productId = productId;
       }

       public void displayInfo() {
              System.out.println("Product details: ");
              System.out.println("Product Id: " + productId);
              System.out.println("Product name: " + name);
              System.out.println("Product Price: " + price);
       }

       public void applyDiscount(double discount) {
              System.out.println("Price before discount: " + price);
              double finalPrice = price - (price * (discount / 100));
              System.out.println("Price after discount: " + finalPrice);
       }
}

class WashingMachine extends ElectronicsProduct {
       private int warranty;

       public WashingMachine(String productId, String name, double price, int warranty) {
              super(productId, name, price);
              this.warranty = warranty;
       }

       public int getWarranty() {
              return warranty;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Product warranty: " + warranty + " months");
       }

       public void extendWarranty(int months) {
              System.out.println("Warranty before extension: " + warranty + " months");
              warranty = warranty + months;
              System.out.println("Warranty after extension: " + warranty + " months");
       }

}

public class TwentyFour {
       public static void main(String[] args) {
              ElectronicsProduct eProduct1 = new ElectronicsProduct("ABC123", "Fan", 1500);
              ElectronicsProduct eProduct2 = new ElectronicsProduct("PQR456", "Cooler", 8000);
              WashingMachine wMachine = new WashingMachine("XYZ789", "Godrej Washing machine", 10000, 24);

              eProduct1.displayInfo();
              System.out.println();
              eProduct2.displayInfo();
              System.out.println();
              wMachine.displayInfo();
              System.out.println();

              System.out.println("Applying discount on washing machine: ");
              wMachine.applyDiscount(10);
              System.out.println();

              System.out.println("Extending warranty of washing machine: ");
              wMachine.extendWarranty(12);
       }
}
