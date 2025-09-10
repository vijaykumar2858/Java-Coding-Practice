// Write a Java program to compute the floor division and floor modulus of the given dividend and divisor.

// NOTE: (1) floor division(/): Floor division divides two numbers and rounds down the result to the nearest integer. 
// eg.1 int result = Math.floorDiv(7, 3); // result = 2 (because 7 / 3 = 2.33, floor of 2.33 is 2)
// Always rounds down (toward negative infinity), even for negative numbers: 👇
// eg.2 ystem.out.println(Math.floorDiv(-7, 3)); // Output: -3 (because -7 / 3 = -2.33, floor is -3)

// (2) floor modulus(%, Math.floorMod() for consistency): Floor modulus gives the remainder of the floor division, ensuring that the result is always non-negative. 
// Floor Modulus = a − ( Floor Division × b)
// eg.1 System.out.println(-7 % 3);                  // Output: -1 (default modulus behavior)
// eg.2 System.out.println(Math.floorMod(-7, 3));    // Output: 2 (floor modulus)

public class ComputeFloorDivisionAndModulus {
       public static void main(String[] args) {
              int x = -2365;
              int y = 125;
              System.out.println();
              System.out.println("Floor division using '/' operator: " + (x / y));
              System.out.println("Floor division using floorDiv() method is: " + Math.floorDiv(x, y));
              System.out.println();
              System.out.println("Floor modulus using '%' operator: " + (x % y));
              System.out.println("Floor modulus using floorMod() method is: " + Math.floorMod(x, y));
       }
}
