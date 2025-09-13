// 9. Write a Java program to create an abstract class Instrument with abstract methods play() and tune(). Create subclasses for Glockenspiel and Violin that extend the Instrument class and implement the respective methods to play and tune each instrument.

abstract class Instrument {
       public abstract void play();

       public abstract void tune();
}

class Violin extends Instrument {
       public void play() {
              System.out.println("Violin is played by drawing a bow (with horsehair) across its four strings.");
       }

       public void tune() {
              System.out.println(
                            "Violin Standard tuning is in perfect fifths - G, D, A, E (from lowest to highest string). ");
       }
}

class Glockenspiel extends Instrument {
       public void play() {
              System.out.println(
                            "Glockenspiel is a percussion instrument with metal bars arranged like a piano keyboard.");
       }

       public void tune() {
              System.out.println(
                            "Glockenspiel is The bars are factory-tuned to precise pitches in the chromatic scale.");
       }
}

public class Ninth {
       public static void main(String[] args) {
              Instrument violin = new Violin();
              Instrument glockenspiel = new Glockenspiel();

              violin.play();
              violin.tune();
              System.out.println();

              glockenspiel.play();
              glockenspiel.tune();
       }
}
