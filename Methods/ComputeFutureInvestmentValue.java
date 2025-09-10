// Write a Java method to compute the future investment value at a given interest rate for a specified number of years.
// Note: interest is (Monthly compounded)
// Compound interest formula : A = P(1+r/n)^nt
// A = final amount | P = principal amount | r = rate of interest | n = number of times interest applied per year | t = no. of years 
// Here n is 12 because the amount is compunded monthly 

import java.util.Scanner;

public class ComputeFutureInvestmentValue {

       public static void future_investment(double pa, double si, int years) {
              System.out.println("Years          Future value");
              for (int t = 1; t <= years; t++) {
                     double finalAmount = pa * Math.pow(((1 + si / 12)), (t * 12));
                     System.out.println(t + "                   " + String.format("%.2f", finalAmount));

                     // String.format("%.2f", finalAmount) → Converts finalAmount to a string with 2 decimal places. The + operator concatenates it with t and spaces.

              }
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.println("Enter the investement amount: ");
              double invest = in.nextDouble();
              System.out.println("Enter the rate of interest: ");
              double interest = in.nextDouble();
              System.out.println("Enter the number of years: ");
              int years = in.nextInt();

              interest /= 100; //convert the interest rate from a percentage(5%) to a decimal(0.05)

              future_investment(invest, interest, years);

              in.close();
       }
}
