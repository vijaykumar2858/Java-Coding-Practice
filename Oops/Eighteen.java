// 18. Write a Java program to create a class called "Restaurant" with attributes for menu items, prices, and ratings, and methods to add and remove items, and to calculate average rating.

import java.util.ArrayList;

class Restaurant {
       private ArrayList<String> items = new ArrayList<>();
       private ArrayList<Double> prices = new ArrayList<>();
       private ArrayList<Integer> ratings = new ArrayList<>();
       private ArrayList<Integer> itemCount = new ArrayList<>(); // It is for counting votes of rating of each item(e.g. Burger get 4 time rating)

       public void addItem(String item, double price) {
              items.add(item);
              prices.add(price);
              ratings.add(0);
              itemCount.add(0);
       }

       public void removeItem(String item) {
              int index = items.indexOf(item);
              if (index >= 0) {
                     items.remove(index); // Remove item
                     prices.remove(index); // Remove that item price
                     ratings.remove(index); // Remove that item ratings
                     itemCount.remove(index); // Remove that item count
              }
       }

       public void addRating(String item, int rating) {
              int index = items.indexOf(item);
              if (index >= 0) {
                     // Get() --> method to access elements of arraylist through index
                     int currentRating = ratings.get(index); // Get the current rating of the item
                     int currentCount = itemCount.get(index); // Get the current item count of the item

                     // Set() -->  method to add/set elements of arralist 
                     ratings.set(index, currentRating + rating); // Update the rating of the item
                     itemCount.set(index, currentCount + 1); // Update the item count of the item
              }
       }

       // Method to get average rating per item 
       public double getAverageRating(String item) {
              int index = items.indexOf(item);
              if (index >= 0) {
                     int totalRating = ratings.get(index);
                     int totalCount = itemCount.get(index);
                     return totalCount > 0 ? (double) totalRating / totalCount : 0.0;
              } else {
                     return 0.0;
              }

       }

       // Method to display menu items with price
       public void displayInfo() {
              for (int i = 0; i < items.size(); i++) {
                     System.out.println(items.get(i) + " : $" + prices.get(i));
              }
       }

       // Method to calculate average rating of all item (Restaurant)
       public double calculateAverageRating() {
              double totalRating = 0;
              int totalVotes = 0;
              for (int i = 0; i < ratings.size(); i++) {
                     // Addition of ratings of every item (comes from addtion of rating of per item)
                     totalRating += ratings.get(i); // sum of all ratings
                     totalVotes += itemCount.get(i); // sum of all votes
              }
              return totalVotes > 0 ? totalRating / totalVotes : 0.0;
       }

}

public class Eighteen {
       public static void main(String[] args) {
              Restaurant restaurant = new Restaurant();
              restaurant.addItem("Burger", 30);
              restaurant.addItem("Pasta", 40);
              restaurant.addItem("Momos", 60);
              restaurant.addRating("Burger", 9); // out of 10
              restaurant.addRating("Burger", 10);
              restaurant.addRating("Pasta", 7);
              restaurant.addRating("Pasta", 6);
              restaurant.addRating("Momos", 8);

              System.out.println("Menu items are: ");
              restaurant.displayInfo();
              System.out.println();

              System.out.println("Items Average ratings are: ");
              System.out.println("Burger: " + restaurant.getAverageRating("Burger"));
              System.out.println("Pasta: " + restaurant.getAverageRating("Pasta"));
              System.out.println("Momos: " + restaurant.getAverageRating("Momos"));
              System.out.println();

              System.out.println("Average rating of all items collectively: " + restaurant.calculateAverageRating());
              System.out.println();

              System.out.println("Remove Pasta from the above menu: ");
              restaurant.removeItem("Pasta");
              System.out.println("The Updated menu: ");
              restaurant.displayInfo();

       }
}
