// 22. Write a Java program to create a class called "Customer" with attributes for name, email, and purchase history. Implement methods to add purchases to the history and calculate total expenditure. Create a subclass "LoyalCustomer" that adds a discount rate attribute and a method to apply the discount.

import java.util.ArrayList;

class Customer {
       private String name;
       private String email;
       private ArrayList<Double> purchases = new ArrayList<>();

       public Customer(String name, String email) {
              this.name = name;
              this.email = email;
       }

       public String getName() {
              return name;
       }

       public String getEmail() {
              return email;
       }

       public void addPurchase(double purchase) {
              purchases.add(purchase);
       }

       public ArrayList<Double> getPurchases() {
              return purchases;
       }

       public double calculateExpenses() {
              double total = 0;
              for (int i = 0; i < purchases.size(); i++) {
                     total = total + purchases.get(i);
              }
              return total;
       }

}

class LoyalCustomer extends Customer {
       private double discountRate;
       // private double actualPrice;

       public LoyalCustomer(String name, String email, double discountRate) {
              super(name, email);
              this.discountRate = discountRate;
       }

       public void addPurchase(double purchase) {
              super.addPurchase(purchase);
       }

       public void applyDiscount(double actualPrice) {
              System.out.println("Apply discount: " + discountRate + "%");
              System.out.println("Price before discount: " + actualPrice);
              actualPrice = actualPrice - (actualPrice * (discountRate / 100));
              System.out.println("Price after discount: " + actualPrice);
       }
}

public class TwentyTwo {
       public static void main(String[] args) {
              Customer customer1 = new Customer("Vijay", "abc123@gmail.com");
              customer1.addPurchase(55);
              customer1.addPurchase(150);
              System.out.println("Total expenses for " + customer1.getName() + ": " + customer1.calculateExpenses());
              System.out.println();

              LoyalCustomer lCustomer1 = new LoyalCustomer("Nitish", "pqr456@gmail.com", 5);
              lCustomer1.addPurchase(552);
              lCustomer1.addPurchase(70);
              System.out.println("Total expenses for " + lCustomer1.getName() + ": " + lCustomer1.calculateExpenses());

       }
}
