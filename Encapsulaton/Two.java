// 2. Write a Java program to create a class called BankAccount with private instance variables accountNumber and balance. Provide public getter and setter methods to access and modify these variables.

class BankAccount {
       private String accountNumber;
       private double balance;

       public void setAccountNumber(String accountNumber) {
              this.accountNumber = accountNumber;
       }

       public void setBalance(double balance) {
              this.balance = balance;
       }

       public String getAccountNumber() {
              return accountNumber;
       }

       public double getBalance() {
              return balance;
       }
}

public class Two {
       public static void main(String[] args) {
              BankAccount bankAccount = new BankAccount();
              bankAccount.setAccountNumber("0849001703092720");
              bankAccount.setBalance(987);

              System.out.println("Vijay bank account number: " + bankAccount.getAccountNumber());
              System.out.println("Vijay bank balance: " + bankAccount.getBalance());
       }
}
