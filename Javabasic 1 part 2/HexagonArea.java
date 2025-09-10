// Write a Java program to compute hexagon area.
// Area of Hexagone= (3√3*l*l)/2; l=length of side & 3√3=5.19 

import java.util.Scanner;

public class HexagonArea {

       public static double hexagon_area(double length) {
              return (6 * length * length) / (4 * Math.tan(Math.PI / 6));
       }

       public static void main(String[] args) {
              Scanner sc = new Scanner(System.in);
              System.out.println("Enter the lenght of the side of Hexagone: ");
              double length = sc.nextInt();
              System.out.println("The area of Hexagone is: " + hexagon_area(length));

              sc.close();
       }
}

// Question: Why we using double instead of int 
// Problem: Typecasting Issue: Math.tan(Math.PI / 6) returns a double, but you're explicitly casting it to int, which makes it 0 (since Math.tan(Math.PI / 6) ≈ 0.577, and (int) 0.577 = 0). That means the denominator becomes 4 * 0 = 0, leading to division by zero, which causes an error.

// Solution: If you use double instead of int, then Math.tan(Math.PI / 6) remains 0.577, preventing division by zero.
