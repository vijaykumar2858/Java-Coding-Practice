// 23. Write a Java program to create a class called "Course" with attributes for course name, instructor, and credits. Create a subclass "OnlineCourse" that adds attributes for platform and duration. Implement methods to display course details and check if the course is eligible for a certificate based on duration.

class Course {
       private String name;
       private String instructor;
       private double credits;

       public Course(String name, String instructor, double credits) {
              this.name = name;
              this.instructor = instructor;
              this.credits = credits;
       }

       public void displayInfo() {
              System.out.println("Course details: ");
              System.out.println("Course name: " + name);
              System.out.println("Course instructor: " + instructor);
              System.out.println("Course credits: " + credits);
       }
}

class OnlineCourse extends Course {
       private String platform;
       private int duration;

       public String getPlatform() {
              return platform;
       }

       public int getDuration() {
              return duration;
       }

       public OnlineCourse(String name, String instructor, double credits, String platform, int duration) {
              super(name, instructor, credits);
              this.platform = platform;
              this.duration = duration;
       }

       public void displayInfo() {
              super.displayInfo();
              System.out.println("Course platform: " + platform);
              System.out.println("Course duration: " + duration+" months");
       }

       public void checkDuration(int months) {
              if (months >= 1 || months <= 12) {
                     System.out.println("Yes: Course is elligible for certification");
              } else {
                     System.out.println("No: Course is not elligible for certification");
              }
       }
}

public class TwentyThree {
       public static void main(String[] args) {
              Course course1 = new Course("Java with dsa", "Raghav garg", 7);
              Course course2 = new Course("Python with dsa", "Alakh pandey", 5);
              OnlineCourse oCourse1 = new OnlineCourse("Data Science", "Rahul kodan", 9, "Pw skills", 4);
              OnlineCourse oCourse2 = new OnlineCourse("Data Analyst", "Ritu Kadyan", 8, "College Wallah", 6);

              course1.displayInfo();
              System.out.println();
              course2.displayInfo();
              System.out.println();
              oCourse1.displayInfo();
              System.out.println();
              oCourse2.displayInfo();
              System.out.println();

              System.out.println("Checking cerfication elligibility for Data science course: ");
              oCourse1.checkDuration(oCourse1.getDuration());
       }
}
