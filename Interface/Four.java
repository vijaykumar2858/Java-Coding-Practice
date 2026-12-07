// 4. Write a Java programming to create a banking system with three classes - Bank, Account, SavingsAccount, and CurrentAccount. The bank should have a list of accounts and methods for adding them. Accounts should be an interface with methods to deposit, withdraw, calculate interest, and view balances. SavingsAccount and CurrentAccount should implement the Account interface and have their own unique methods.

import java.util.ArrayList;
import java.util.Iterator;

interface Account {
       void deposit(double amount);

       void withdraw(double amount);

       void viewBalance();
}

class Bank {
       ArrayList<Account> accounts = new ArrayList<>();

       public ArrayList<Account> getAccounts() {
              return accounts;
       }

       public void addAccount(Account sAccount1) {
              accounts.add(sAccount1);
       }

}

class SavingsAccount implements Account {
       private double balance;
       private String accountNumber;

       public SavingsAccount(String accountNumber, double balance) {
              this.accountNumber = accountNumber;
              this.balance = balance;
       }

       public void deposit(double amount) {
              balance += amount;
              System.out.println(amount + "$ deposit successfully.");
              System.out.println("Updated balance is: " + balance + "$");
       }

       public void withdraw(double amount) {
              if (balance - amount >= 100) {
                     balance -= amount;
                     System.out.println(amount + "$ withdrawl successfully.");
                     System.out.println("Updated balance is: " + balance + "$");
              } else {
                     System.out.println("Minimum balance 100$ is required.");
              }
       }

       public void calculateInterest(int month, double interest) { // per annum
              double monthIntereset = interest / 12;
              double finalIntereset = (balance * monthIntereset * month);
              System.out.println("Total interset on your amount: " + finalIntereset);
       }

       public void viewBalance() {
              System.out.println("Savings Account Balance is: " + balance);
       }

       @Override
       public String toString() {
              return "SavingsAccount{accountNumber='" + accountNumber + "', Intial Deposit=" + balance + "}";
       }

}

class CurrentAccount implements Account {
       private String accountNumber;
       private double balance;

       public CurrentAccount(String accountNumber, double balance) {
              this.accountNumber = accountNumber;
              this.balance = balance;
       }

       public void deposit(double amount) {
              balance += amount;
              System.out.println(amount + "$ deposit successfully.");
              System.out.println("Updated balance is: " + balance + "$");
       }

       public void withdraw(double amount) {
              if (balance - amount >= -1000) {
                     balance -= amount;
                     System.out.println(amount + "$ withdrawl successfully.");
                     System.out.println("Updated balance is: " + balance + "$");
              } else {
                     System.out.println("Overdraft limit is -1000$.");
              }
       }

       public void viewBalance() {
              System.out.println("Current Account Balance is: " + balance);
       }

       @Override
       public String toString() {
              return "CurrentAccount{accountNumber='" + accountNumber + "', Intial Deposit=" + balance + "}";
       }

}

public class Four {
       public static void main(String[] args) {
              Bank bank = new Bank();
              SavingsAccount sAccount = new SavingsAccount("PNB084900170", 2000);
              CurrentAccount cAccount = new CurrentAccount("SBI15168700", 5000);
              bank.addAccount(sAccount);
              bank.addAccount(cAccount);
              System.out.println(bank.getAccounts());
              System.out.println();

              System.out.println("Now deposit 100$ to savingsAccount.");
              sAccount.deposit(100);
              System.out.println();

              System.out.println("Now deposit 500$ to savingsAccount.");
              cAccount.deposit(500);
              System.out.println();

              System.out.println("Withdraw 150$ from savingsAccount.");
              sAccount.withdraw(150);
              System.out.println();

              sAccount.viewBalance();
              cAccount.viewBalance();
              System.out.println();

              System.out.println("After applying interest on Savings A/c for 1 year:");
              sAccount.calculateInterest(12, 1.25);

       }
}
