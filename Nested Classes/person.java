// Inner Class with Constructor: Write a Java program to create an outer class called Person with an inner class Address. The Address class should have a constructor that takes parameters city and state. Create an instance of Address from the Person class and print the address details.

public class person {

       public class address {
              private String city;
              private String state;

              address(String city, String state) {
                     this.city = city;
                     this.state = state;
              }

              void display() {
                     System.out.println("State name: " + state);
                     System.out.println("City name: " + city);
              }
       }

       public static void main(String[] args) {
              person myPerson = new person();
              person.address myAddress = myPerson.new address("Siwan", "Haryana");
              myAddress.display();
       }
}
