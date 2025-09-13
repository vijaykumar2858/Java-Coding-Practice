// 8. Write a Java program to create a class called Book with private instance variables title, author, and price. Provide public getter and setter methods to access and modify these variables. Add a method called applyDiscount() that takes a percentage as a parameter and reduces the price by that percentage.

class Book {
       private String title;
       private String author;
       private double price;

       public void setTitle(String title) {
              this.title = title;
       }

       public void setauthor(String author) {
              this.author = author;
       }

       public void setPrice(double price) {
              this.price = price;
       }

       public String getTitle() {
              return title;
       }

       public String getAuthor() {
              return author;
       }

       public double getPrice() {
              return price;
       }

       public double applyDiscount(double percentage) {
              return price - (price * (percentage / 100));
       }
}

public class Eighth {
       public static void main(String[] args) {
              Book book = new Book();
              book.setTitle("Bhagwad Geeta");
              book.setauthor("Shree Krishna");
              book.setPrice(200);

              System.out.println("Book Title: " + book.getTitle());
              System.out.println("Book Author: " + book.getAuthor());
              System.out.println("Book Price: " + book.getPrice());
              System.out.println("Book price after discount: " + book.applyDiscount(5));
       }
}
