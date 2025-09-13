// 12. Write a Java program to create a class called Account with private instance variables accountNumber, accountHolder, and balance. Provide public getter and setter methods to access and modify these variables. Add a method called deposit() that takes an amount and increases the balance by that amount, and a method called withdraw() that takes an amount and decreases the balance by that amount.

class Account {
       private long accountNumber;
       private String accountHolder;
       private double balance;

       public void setAccountNumber(long accountNumber) {
              this.accountNumber = accountNumber;
       }

       public void setAccountHolder(String accountHolder) {
              this.accountHolder = accountHolder;
       }

       public void setBalance(double balance) {
              this.balance = balance;
       }

       public long getAccountNumber() {
              return accountNumber;
       }

       public String getAccountHolder() {
              return accountHolder;
       }

       public double getBalance() {
              return balance;
       }

       public double deposit(double amount) {
              return balance += amount;
       }

       public double withdraw(double amount) {
              return balance -= amount;
       }

}

public class Twelve {
       public static void main(String[] args) {
              Account account = new Account();
              account.setAccountNumber(849001703092720L);
              account.setAccountHolder("Vijay");
              account.setBalance(1000);

              System.out.println("Account Number: " + account.getAccountNumber());
              System.out.println("Account Holder: " + account.getAccountHolder());
              System.out.println("Account Balance: " + account.getBalance());
              System.out.println("Account Balance after deposit: " + account.deposit(500));
              System.out.println("Account Balance after withdraw: " + account.withdraw(300));
       }
}
