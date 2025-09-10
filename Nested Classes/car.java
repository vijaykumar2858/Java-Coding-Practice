// Local Class: Write a Java program to create a class called Car with a method startEngine(). Inside this method, define a local class Engine that has a method run(). The run() method should print "Engine is running". Instantiate and call the run() method from within the startEngine() method.

public class car {
       void startEngine() {
              class Engine {
                     void run() {
                            System.out.println("Engine is running");
                     }
              }
              Engine engine = new Engine();
              engine.run();
       }

       public static void main(String[] args) {
              car car1 = new car();
              car1.startEngine();
       }
}
