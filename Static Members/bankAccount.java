// Static Members in Different Contexts : Write a Java program to create a class called "BankAccount" with instance variables 'accountNumber' and balance, and static variables 'bankName' and 'interestRate'. Provide static methods to get and set the static variables. Create several 'BankAccount' objects and print their details along with the static variables.

public class bankAccount {
       // Instance variable
       private String accountNumber;
       private double balance;

       // Static variable
       private static String bankName;
       private static double interestRate;

       // Constructor to initialize instance variables
       public bankAccount(String accountNumber, double balance) {
              this.accountNumber = accountNumber;
              this.balance = balance;
       }

       public static String getBankName() {
              return bankName;
       }

       public static void setBankName(String bankName) {
              bankAccount.bankName = bankName;
       }

       public static double getInterestRate() {
              return interestRate;
       }

       public static void setInterestRate(double interestRate) {
              bankAccount.interestRate = interestRate;
       }

       public void printDetails() {
              System.out.println("Account Number: " + accountNumber);
              System.out.println("Balance: " + balance);
              System.out.println("Bank Name: " + bankName);
              System.out.println("Interest Rate: " + interestRate + "%");
       }

       public static void main(String[] args) {
              // Set static variables
              bankAccount.setBankName("National Bank");
              bankAccount.setInterestRate(3.5);

              bankAccount bank1 = new bankAccount("123456789", 1000.00);
              bankAccount bank2 = new bankAccount("987654321", 2000.00);

              bank1.printDetails();
              System.out.println();
              bank2.printDetails();
       }
}
