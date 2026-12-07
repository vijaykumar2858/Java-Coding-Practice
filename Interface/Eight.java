// 8. Write a Java program to create an interface Playable with a method play() that takes no arguments and returns void. Create three classes Football, Volleyball, and Basketball that implement the Playable interface and override the play() method to play the respective sports.

interface Playable {
       void play();
}

class Football implements Playable {
       public void play() {
              System.out.println("Football is played.");
       }
}

class Volleyball implements Playable {
       public void play() {
              System.out.println("Vollyball is played.");
       }
}

class Basketball implements Playable {
       public void play() {
              System.out.println("Basketball is played.");
       }
}

public class Eight {
       public static void main(String[] args) {
              Football football = new Football();
              Volleyball volleyball = new Volleyball();
              Basketball basketball = new Basketball();

              football.play();
              volleyball.play();
              basketball.play();
       }
}
