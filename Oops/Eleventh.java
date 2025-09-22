// 11. Write a Java program to create a class called "Library" with a collection of books and methods to add and remove books

import java.util.ArrayList;

class Library {

       // Array list declaration and intialisation of empty array list
       private ArrayList<String> books = new ArrayList<>();

       // Getter of arraylist --> to print/read the full arraylist
       public ArrayList<String> getBooks() {
              return books;
       }

       // Setter of arraylist --> Replace the whole list with a new one.
       public void setBooks(ArrayList<String> books) {
              this.books = books;
       }

       // To add element in arrayList
       public void addBook(String book) {
              books.add(book);
       }

       // To remove element in arrayList
       public void removeBook(String book) {
              books.add(book);
       }
}

public class Eleventh {
       public static void main(String[] args) {
              Library science = new Library();
              Library arts = new Library();
              science.addBook("Physics");
              science.addBook("Maths");
              science.addBook("Chemistry");
              System.out.println("The books in science section: " + science.getBooks());
              System.out.println();

              arts.addBook("History");
              arts.addBook("Civics");
              arts.addBook("Geography");
              arts.addBook("Economics");
              System.out.println("The books in Arts section: " + arts.getBooks());
       }
}
