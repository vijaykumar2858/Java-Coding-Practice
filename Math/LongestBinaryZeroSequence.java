// Write a Java program to find the length of the longest sequence of zeros in binary representation of an integer.
// Difficulty : Medium

import java.util.Scanner;

public class LongestBinaryZeroSequence {

       public static int findLongestZeroSequence(int num) {
              String binary = Integer.toBinaryString(num); // Convert to binary
              System.out.println("Binary number is: " + binary);
              String[] zeroGroups = binary.split("1"); // Split at '1' to get groups of zeros

              int maxZeros = 0;

              // Ignore the last group if the binary number ends in zero (as trailing zeros don't count)
              for (int i = 1; i < zeroGroups.length - 1; i++) {
                     maxZeros = Math.max(maxZeros, zeroGroups[i].length());
              }

              return maxZeros;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter an integer: ");
              int num = in.nextInt();

              int longestZeroSeq = findLongestZeroSequence(num);
              System.out.println("Longest sequence of zeros in binary representation: " + longestZeroSeq);

              in.close();
       }
}
