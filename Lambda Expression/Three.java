// 3. Convert strings to upper/lowercase using lambda

interface ConvertString {
       void upperCase(String str);
}

public class Three {
       public static void main(String[] args) {
              ConvertString cString = str -> {
                     System.out.println("Original String: " + str);
                     System.out.println("String in uppercase: " + str.toUpperCase());
                     System.out.println("String in lowercase: " + str.toLowerCase());
              };
              cString.upperCase("Vijay");
       }
}
