// 7. Write a Java program to create a class called "Bank" with a collection of accounts and methods to add and remove accounts, and to deposit and withdraw money. Also define a class called "Account" to maintain account details of a particular customer.

import java.util.ArrayList;

class Account {
       private String name;
       private String accountNumber;
       private double balance;

       public Account(String name, String accountNumber, double balance) {
              this.accountNumber = accountNumber;
              this.name = name;
              this.balance = balance;
       }

       public String getName() {
              return name;
       }

       public void setName(String name) {
              this.name = name;
       }

       public String getAccountNumber() {
              return accountNumber;
       }

       public void setAccountNumber(String accountNumber) {
              this.accountNumber = accountNumber;
       }

       public double getBalance() {
              return balance;
       }

       public void setBalance(double balance) {
              this.balance = balance;
       }

       public void deposit(double amount) {
              balance += amount;
       }

       public void withdraw(double amount) {
              balance -= amount;
       }

       // Method to retrieve the account information
       public String getAccountInfo() {
              // Return a string containing the name, account number, and balance
              return "Name: " + name + ", Account Number: " + accountNumber + ", Balance: " + balance;
       }
}

class Bank {
       // Declare a static ArrayList to store the collection of Bank Accounts
       private ArrayList<Account> accounts;

       // Constructor for the Bank class
       public Bank() {
              // Initialize the accounts ArrayList
              accounts = new ArrayList<Account>();
       }

       public void addAccount(Account account) {
              accounts.add(account);
       }

       public void removeAccount(Account account) {
              accounts.remove(account);
       }

       // Method to deposit money into a specific Account
       public void depositMoney(Account account, double amount) {
              account.deposit(amount);
       }

       // Method to withdraw money from a specific Account
       public void withdrawMoney(Account account, double amount) {
              account.withdraw(amount);
       }

       // Method to get the list of all accounts
       public ArrayList<Account> getAccounts() {
              return accounts;
       }
}

public class Seventh {
       public static void main(String[] args) {
              Bank bank = new Bank();

              // Create three new Account objects with initial details
              Account account1 = new Account("Peter Irmgard", "C0011", 5000);
              Account account2 = new Account("Katja Ruedi", "C0121", 4500);
              Account account3 = new Account("Marcella Gebhard", "C0222", 20000);

              // Add the three accounts to the bank
              bank.addAccount(account1);
              bank.addAccount(account2);
              bank.addAccount(account3);

              // Retrieve the list of accounts from the bank
              ArrayList<Account> accounts = bank.getAccounts();

              // Loop through each account in the accounts list
              for (Account account : accounts) {
                     // Print the account information for each account
                     System.out.println(account.getAccountInfo());
              }

              // Print a message indicating the start of a deposit transaction
              System.out.println("\nAfter depositing 1000 into account1:");
              // Deposit 1000 into account1
              bank.depositMoney(account1, 1000);
              // Print the updated account information for account1
              System.out.println(account1.getAccountInfo());

              // Print a message indicating no transaction for account2
              System.out.println("No transaction in account2:");
              // Print the account information for account2
              System.out.println(account2.getAccountInfo());

              // Print a message indicating the start of a withdrawal transaction
              System.out.println("After withdrawing 5000 from account3:");
              // Withdraw 5000 from account3
              bank.withdrawMoney(account3, 5000);
              // Print the updated account information for account3
              System.out.println(account3.getAccountInfo());
       }
}
