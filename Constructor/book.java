// Constructor Overloading: Write a Java program to create a class called "Book" with instance variables title, author, and price. Implement a default constructor and two parameterized constructors:
// One constructor takes title and author as parameters.
// The other constructor takes title, author, and price as parameters.
// Print the values of the variables for each constructor.

public class book {

       private String title;
       private String author;
       private int price;

       public book() {
              this.title = "Unknown";
              this.author = "Unknown";
              this.price = 0;
       }

       public book(String title, String author) {
              this.title = title;
              this.author = author;
              this.price = 0;
       }

       public book(String title, String author, int price) {
              this.title = title;
              this.author = author;
              this.price = price;
       }

       public static void main(String[] args) {
              book book1 = new book();
              book book2 = new book("The psychology of money", "Morgan Housel");
              book book3 = new book("Coffe can investing", "Saurabh Mukherjea", 250);
              System.out.println("Book1 Title: " + book1.title);
              System.out.println("Book1 Author: " + book1.author);
              System.out.println("Book1 Price: " + book1.price);

              System.out.println("Book2 Title: " + book2.title);
              System.out.println("Book2 Author: " + book2.author);
              System.out.println("Book2 Price: " + book2.price);

              System.out.println("Book3 Title: " + book3.title);
              System.out.println("Book3 Author: " + book3.author);
              System.out.println("Book3 Price: " + book3.price);
       }
}
