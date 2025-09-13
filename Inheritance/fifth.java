// 5. Write a Java program to create a class known as "BankAccount" with methods called deposit() and withdraw(). Create a subclass called SavingsAccount that overrides the withdraw() method to prevent withdrawals if the account balance falls below one hundred.

import java.util.Scanner;

class BankAccount {
       protected float balance = 50;

       public void deposit(float x) {
              balance += x;
              System.out.println("The updated balance is : " + balance);
       }

       public void withdraw(float x) {
              balance -= x;
              System.out.println("The updated balance is : " + balance);
       }

}

class SavingsAccount extends BankAccount {
       public void withdraw(float x) {
              if (balance-x < 100) {
                     System.out.println("Balance is less than 100 so you can't withdraw");
              } else {
                     balance -= x;
                     System.out.println("The updated balance is : " + balance);
              }
       }
}

public class fifth {

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              SavingsAccount s1 = new SavingsAccount();

              System.out.println("Press 1 for deposit & 2 for withdraw");
              int input = in.nextInt();

              if (input == 1) {
                     System.out.println("Enter the amount you want deposit : ");
                     float depo = in.nextFloat();
                     s1.deposit(depo);
              }
              if (input == 2) {
                     System.out.println("Enter the amount you want withdraw : ");
                     float with = in.nextFloat();
                     s1.withdraw(with);
              }

              in.close();

       }
}
