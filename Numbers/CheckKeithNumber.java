// Write a Java program to check whether a number is a Keith Number or not.
// Difficulty: Medium

// Examples of Keith Numbers: 14, 19, 28, 47, 61, 75, 197, 742, 1104, 1537, 2208, 2580, 3684, 4788, 7385, 7647, 7909
// 19 → 1, 9 → 1+9=10, 9+10=19 ✅
// 28 → 2, 8 → 2+8=10, 8+10=18, 10+18=28 ✅
// 47 → 4, 7 → 4+7=11, 7+11=18, 11+18=29, 18+29=47 ✅

import java.util.Scanner;

public class CheckKeithNumber {
       public static int[] getDigits(int n) {
              int size = Integer.toString(n).length();
              int[] arr = new int[size];

              for (int i = size - 1; i >= 0 && n != 0; i--) {
                     arr[i] = n % 10;
                     n = n / 10;
              }
              return arr;
       }

       public static boolean isKeith(int num) {
              int sum = 0;
              int[] arr = getDigits(num); // convert num into array

              while (sum < num) {
                     sum = 0; // because previous sum already added to array last position 
                     for (int i = 0; i < arr.length; i++) {
                            sum += arr[i];
                     }
                     if (sum == num) {
                            return true; // Found Keith number
                     }

                     // Shift elements to the left
                     for (int i = 0; i < arr.length - 1; i++) {
                            arr[i] = arr[i + 1];
                     }
                     arr[arr.length - 1] = sum; // Insert new sum at last position
              }
              return false;
       }

       public static void main(String[] args) {
              Scanner in = new Scanner(System.in);
              System.out.print("Enter a number: ");
              int num = in.nextInt();

              System.out.println("Is " + num + " a Keith number: " + isKeith(num));
              in.close();
       }
}
