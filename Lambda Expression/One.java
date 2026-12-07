// 1. Sum two integers using lambda expression

interface Sum {
       void addition(int num1, int num2);
}

public class One {
       public static void main(String[] args) {
              Sum obj = (num1, num2) -> System.out.println("Sum of two numbers are: " + (num1 + num2));

              obj.addition(1450, 4727);
       }
}
