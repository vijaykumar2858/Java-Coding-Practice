// 3. Write a Java program to create an abstract class BankAccount with abstract methods deposit() and withdraw(). Create subclasses: SavingsAccount and CurrentAccount that extend the BankAccount class and implement the respective methods to handle deposits and withdrawals for each account type.

abstract class BankAccount {

       public abstract void deposit(double amount);

       public abstract void withdraw(double amount);
}

class SavingsAccount extends BankAccount {
       private double balance = 100;

       public void deposit(double amount) {
              System.out.println("Savings A/c: Intial Balance: " + balance);
              balance += amount;
              System.out.println("Deposit of: " + amount + " successful. " + "Current Balance: " + balance);
       }

       public void withdraw(double amount) {
              System.out.println("Savings A/c: Intial Balance: " + balance);
              if (balance - amount >= 100) {
                     balance -= amount;
                     System.out.println("Withdraw of: " + amount + " successful. " + "Current Balance: " + balance);

              } else {
                     System.out.println("Minimum balance 100 required");
                     System.out.println("Current balance: " + balance);
              }
       }

}

class CurrentAccount extends BankAccount {
       private final double minbalance = -1000; // Minimum balance can go upto -1000
       private double balance = 1000;

       public void deposit(double amount) {
              System.out.println("Current A/c: Intial Balance: " + balance);
              balance += amount;
              System.out.println("Deposit of: " + amount + " successful. " + "Current Balance: " + balance);
       }

       public void withdraw(double amount) {
              System.out.println("Current A/c: Intial Balance: " + balance);
              if (balance - amount >= minbalance) {
                     balance -= amount;
                     System.out.println("Withdraw of: " + amount + " successful. " + "Current Balance: " + balance);
              } else {
                     System.out.println("Balance can go upto -1000 ");
                     System.out.println("Current balance: " + balance);
              }
       }
}

public class three {
       public static void main(String[] args) {
              SavingsAccount saving = new SavingsAccount();
              saving.deposit(500);
              saving.withdraw(400);
              saving.withdraw(200);
              System.out.println();

              CurrentAccount current = new CurrentAccount();
              current.deposit(5000);
              current.withdraw(4000);
              current.withdraw(3000);
              current.withdraw(2000);
       }
}
