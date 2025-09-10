public class ma {

       public static int changeDigit(String n) {
              String result = n.substring(1, n.length());
              result = result.concat(n.substring(0, 1));
              return Integer.valueOf(result);
       }

       public static void main(String[] args) {
              int n = changeDigit(Integer.toString(197));
              System.out.println(n);

       }
}
