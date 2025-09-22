// 13. Write a Java program to create a class called "Inventory" with a collection of products and methods to add and remove products, and to check for low inventory.

import java.util.ArrayList;

class Inventory {

       private String name;
       private int quantity;

       public Inventory(String name, int quantity) {
              this.name = name;
              this.quantity = quantity;
       }

       public String getName() {
              return name;
       }

       public void setName(String name) {
              this.name = name;
       }

       public int getQuantity() {
              return quantity;
       }

       public void setQuantity(int quantity) {
              this.quantity = quantity;
       }

       // Array list declaration and intialisation of empty array list
       private ArrayList<String> products = new ArrayList<>();

       // Getter of arraylist --> to print/read the full arraylist
       public ArrayList<String> geArrayList() {
              return products;
       }

       // To add element in arrayList
       public void addProduct(String product) {
              products.add(product);
       }

       // To remove element in arrayList
       public void removeProduct(String product) {
              products.remove(product);
       }

       public void checkInventory() {
              if (quantity < 100) {
                     System.out.println(name + " is running low on inventory. Current quantity: " + quantity);
              } else {
                     System.out.println(name + "'s inventory is full");
              }
       }
}

public class Thirteen {
       public static void main(String[] args) {
              Inventory product1 = new Inventory("Smartphone", 100);
              Inventory product2 = new Inventory("Laptop", 100);
              Inventory product3 = new Inventory("Tablet", 80);

              System.out.println("Check Low inventory: ");
              product1.checkInventory();
              product2.checkInventory();
              product3.checkInventory();
              System.out.println();

              System.out.println("Remove Tablet from the low inventory: ");
              product3.setQuantity(100);
              product1.checkInventory();
              product2.checkInventory();
              product3.checkInventory();

       }
}
