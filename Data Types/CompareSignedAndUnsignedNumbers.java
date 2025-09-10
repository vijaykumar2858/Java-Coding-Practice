// Write a Java program to compare two signed and unsigned numbers.

// NOTE: (1) If both numbers are positive, unsigned and signed comparisons give the same result.
// (2) If one or both numbers are negative, unsigned comparison behaves differently. Because java change the negative no. into large +ve no. where +ve no. remains same | 
// eg:- -10 (Signed) → 4294967286 (Unsigned) AND 5 (Signed)   → 5 (Unsigned)  
// therefor  1.  -10 < 5  ✅ (True)   2.  -10 > 5 ❌ (False in Signed, True in Unsigned)      

import java.util.Scanner;

public class CompareSignedAndUnsignedNumbers {
       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);

              // Taking input from user
              System.out.print("Enter first number: ");
              int num1 = in.nextInt();
              System.out.print("Enter second number: ");
              int num2 = in.nextInt();

              // Signed comparison
              System.out.println("\n Signed Comparison:");
              if (num1 < num2)
                     System.out.println(num1 + " is less than " + num2);
              else if (num1 > num2)
                     System.out.println(num1 + " is greater than " + num2);
              else
                     System.out.println(num1 + " is equal to " + num2);

              // Unsigned comparison using Integer.compareUnsigned()
              System.out.println("\n Unsigned Comparison:");
              int result = Integer.compareUnsigned(num1, num2);
              if (result < 0)
                     System.out.println("Unsigned: " + num1 + " is less than " + num2);
              else if (result > 0)
                     System.out.println("Unsigned: " + num1 + " is greater than " + num2);
              else
                     System.out.println("Unsigned: " + num1 + " is equal to " + num2);

              in.close();
       }
}
