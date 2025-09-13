// 13. Write a Java program to create a class called Movie with private instance variables title, director, and duration. Provide public getter and setter methods to access and modify these variables. Add a method called getMovieDetails() that returns a formatted string containing the movie details.

class Movie {
       private String title;
       private String director;
       private double duration;

       public String getTitle() {
              return title;
       }

       public void setTitle(String title) {
              this.title = title;
       }

       public String getDirector() {
              return director;
       }

       public void setDirector(String director) {
              this.director = director;
       }

       public double getDuration() {
              return duration;
       }

       public void setDuration(double duration) {
              this.duration = duration;
       }

       public String getMovieDetails() {
              return String.format("This movie named %s is %.2f hours long & directed by %s.", title, duration, director);
       }
}

public class Thirteen {
       public static void main(String[] args) {
              Movie movie = new Movie();
              movie.setTitle("Saiyaara");
              movie.setDirector("Mohit Suri");
              movie.setDuration(2.50);

              System.out.println("Movie Title: " + movie.getTitle());
              System.out.println("Movie Director: " + movie.getDirector());
              System.out.println("Movie Duration: " + movie.getDuration()+" hours");
              System.out.println("Movie details are that: " + movie.getMovieDetails());

       }
}
