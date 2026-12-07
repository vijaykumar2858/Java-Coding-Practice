// 2. Check if a string is empty using lambda

interface CheckString {
       void isStringEmpty(String str);
}

public class Two {
       public static void main(String[] args) {
              CheckString obj = (str) -> {
                     if ((str.isEmpty()))
                            System.out.println("Is String empty: Yes");
                     else
                            System.out.println("Is String empty: No");
              };
              obj.isStringEmpty(""); // Yes
              obj.isStringEmpty("Vijay"); // No
       }

}
