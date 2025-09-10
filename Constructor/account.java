// Constructor with Validation : Write a Java program to create a class called Account with instance variables accountNumber and balance. Implement a parameterized constructor that initializes these variables with validation:
// (1) accountNumber should be non-null and non-empty.
// (2) balance should be non-negative.
// (3) Print an error message if the validation fails.

public class account {
       private String accountNumber;
       private double balance;

       public account(String accountNumber, double balance) {
              if (accountNumber == null || accountNumber.isEmpty()) {
                     System.out.println("Error: Account number cannot be negative or null");
              }
              if (balance < 0) {
                     System.out.println("Error : Balance cannot be negative");
              }
              this.accountNumber = accountNumber;
              this.balance = balance;
       }

       public static void main(String[] args) {
              account obj = new account("123456789", 100.65);

              System.out.println("Account 1 number: " + obj.accountNumber);
              System.out.println("Account 1 Balance: " + obj.balance);

              account obj1 = new account("", 0);
              account obj2 = new account("56789", -5);
       }
}
