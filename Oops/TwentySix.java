// 26. Write a Java program to create a class called "Event" with attributes for event name, date, and location. Create subclasses "Seminar" and "MusicalPerformance" that add specific attributes like number of speakers for seminars and performer list for concerts. Implement methods to display event details and check for conflicts in the event schedule.

import java.time.LocalDate;
import java.util.ArrayList;

class Event {
       private String name;
       private LocalDate date;
       private String location;

       public Event(String name, LocalDate date, String location) {
              this.date = date;
              this.location = location;
              this.name = name;
       }

       public LocalDate getDate() {
              return date;
       }

       public String getName() {
              return name;
       }

       public void displayInfo() {
              System.out.println("Event name: " + name);
              System.out.println("Event location: " + location);
              System.out.println("Event date: " + date);
       }

       public void isConflict(Event e1, Event e2) {
              if (e1.getDate().equals(e2.getDate())) {
                     System.out.println("Conflicts occur: Dates are same.");
              } else {
                     System.out.println("No conflicts: Dates are different.");
              }
       }

}

class Seminar extends Event {
       private int noOfSpeakers;

       public Seminar(String name, LocalDate date, String location, int noOfSpeakers) {
              super(name, date, location);
              this.noOfSpeakers = noOfSpeakers;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("No. of speakers in Seminar: " + noOfSpeakers);
       }
}

class MusicalPerformance extends Event {
       private ArrayList<Performer> performers = new ArrayList<>();

       public MusicalPerformance(String name, LocalDate date, String location) {
              super(name, date, location);
       }

       public ArrayList<Performer> getPerformers() {
              return performers;
       }

       public void addPerformer(Performer performer) {
              performers.add(performer);
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Performers list in Musical Performance: " + getPerformers());
       }
}

class Performer {
       private String name;

       public Performer(String name) {
              this.name = name;
       }

       public String getName() {
              return name;
       }

       // we added this because now it prints objects(mPerformance) data (e.g Arijit Singh, Shreya Ghosal) instead of object address (e.g. Performer@5acf9800) --> it is memory address of object
       public String toString() {
              return name;
       }
}

public class TwentySix {
       public static void main(String[] args) {
              Event event = new Event(null, null, null);
              Seminar seminar = new Seminar("Python: The best fit", LocalDate.of(2025, 9, 21), "GITAM College", 2);
              MusicalPerformance mPerformance = new MusicalPerformance("Saiyaara Tour", LocalDate.of(2025, 9, 22),
                            "Delhi");
              MusicalPerformance mPerformance2 = new MusicalPerformance("Tum hi ho Tour", LocalDate.of(2025, 9, 21),
                            "Mumbai");
              Performer performer1 = new Performer("Faheem Abdullah");
              Performer performer2 = new Performer("Arijit Singh");
              Performer performer3 = new Performer("Shreya Gosal");
              mPerformance.addPerformer(performer1);
              mPerformance2.addPerformer(performer2);
              mPerformance2.addPerformer(performer3);

              System.out.println(seminar.getName() + " details are : ");
              seminar.displayInfo();
              System.out.println();
              System.out.println(mPerformance.getName() + " details are: ");
              mPerformance.displayInfo();
              System.out.println();
              System.out.println(mPerformance2.getName() + " details are: ");
              mPerformance2.displayInfo();
              System.out.println();

              System.out.println("Checking conflicts b/w " + seminar.getName() + " and " + mPerformance2.getName());
              event.isConflict(seminar, mPerformance2);

       }
}
