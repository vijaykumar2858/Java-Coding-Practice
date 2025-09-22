// 17. Write a Java program to create a class called "Movie" with attributes for title, director, actors, and reviews, and methods for adding and retrieving reviews.

import java.util.ArrayList;

class Movie {
       private String title;
       private String director;
       private ArrayList<Actor> actors = new ArrayList<>();
       private ArrayList<Review> reviews = new ArrayList<>();

       public Movie(String title, String director) {
              this.title = title;
              this.director = director;
       }

       public String getTitle() {
              return title;
       }

       public String getDirector() {
              return director;
       }

       public ArrayList<Actor> getActors() {
              return actors;
       }

       public void addActor(Actor actor) {
              actors.add(actor);
       }
       
       public ArrayList<Review> getReviews() {
              return reviews;
       }

       public void addReview(Review review) {
              reviews.add(review);
       }
}

class Actor {
       private String name;

       public Actor(String name) {
              this.name = name;
       }

       public String getName() {
              return name;
       }

       public String toString() {
              return name;
       }

}

class Review {
       private String review;
       private String name;
       private double rating;

       public Review(String review, String name, double rating) {
              this.review = review;
              this.name = name;
              this.rating = rating;
       }

       public String getReview() {
              return review;
       }

       public String getName() {
              return name;
       }

       public double getRating() {
              return rating;
       }

       public String toString() {
              return review + " by " + name + " - " + rating;
       }
}

public class Seventeen {
       public static void main(String[] args) {
              // Movie 1 
              Movie movie1 = new Movie("Saiyara", "Mohit Suri");
              Actor actor1 = new Actor("Ahaan Pandey");
              Actor actor2 = new Actor("Aneet Pada");
              Review review1 = new Review("Super Duper Hit Blockbuster", "Vijay", 9.0);
              Review review2 = new Review("Very heart touching movie", "Nitish", 7.0);

              movie1.addActor(actor1);
              movie1.addActor(actor2);
              movie1.addReview(review1);
              movie1.addReview(review2);

              // Movie 2
              Movie movie2 = new Movie("Kuch kuch hota hai", "Karan Johar");
              Actor actor3 = new Actor("ShahRukh Khan");
              Actor actor4 = new Actor("Kajol Devgan");
              Review review3 = new Review("Old is gold", "Fazal", 10.0);
              Review review4 = new Review("Very lovely and Romantic movie", "Sonu", 9.0);

              movie2.addActor(actor3);
              movie2.addActor(actor4);
              movie2.addReview(review3);
              movie2.addReview(review4);

              System.out.println("Review for: " + movie1.getTitle() + " by " + movie1.getDirector());
              System.out.println("Cast: " + movie1.getActors());
              for (Review review : movie1.getReviews()) {
                     System.out.println(review);
              }
              System.out.println();

              System.out.println("Review for: " + movie2.getTitle() + " by " + movie2.getDirector());
              System.out.println("Cast: " + movie2.getActors());
              for (Review review : movie2.getReviews()) {
                     System.out.println(review);
              }
       }
}
