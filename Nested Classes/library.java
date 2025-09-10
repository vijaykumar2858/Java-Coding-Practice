// Inner Class Accessing Outer Class Members: Write a Java program to create an outer class called Library with an instance variable libraryName. Create an inner class Book with a method getLibraryName() that returns the name of the library. Instantiate the Book class and call the getLibraryName() method.

// Solution 1:Correct Way

public class library {
       private String libraryName; // Instance variable

       private library(String libraryName) { // Constructor
              this.libraryName = libraryName;
       }

       class book {
              String getLibraryName() {
                     return libraryName;
              }
       }

       public static void main(String[] args) {
              library lib = new library("Central");
              library.book b = lib.new book(); // Creating an instance of the inner class Book
              System.out.println("Library Name is: " + b.getLibraryName());
       }
}

// Solution 2: 
/* public class library {
       String libraryName;

       public class book {
              String getLibraryName(String libName) {
                     libraryName = libName;
                     return libraryName;
              }
       }

       String show(String libName) {
              book b = new book();
              return b.getLibraryName(libName);
       }

       public static void main(String[] args) {
              library lib = new library();
              System.out.println("The Library name is: " + lib.show("Student"));

       }
} */