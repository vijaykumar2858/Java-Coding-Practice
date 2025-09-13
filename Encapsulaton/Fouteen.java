// 14. Write a Java program to create a class called Product with private instance variables productName, productCode, and price. Provide public getter and setter methods to access and modify these variables. Add a method called applyDiscount() that takes a percentage and reduces the price by that percentage.

class Product {
       private String productName;
       private String productCode;
       private double productPrice;

       public String getProductName() {
              return productName;
       }

       public void setProductName(String productName) {
              this.productName = productName;
       }

       public String getProductCode() {
              return productCode;
       }

       public void setProductCode(String productCode) {
              this.productCode = productCode;
       }

       public double getProductPrice() {
              return productPrice;
       }

       public void setProductPrice(double productPrice) {
              this.productPrice = productPrice;
       }

       public double applyDiscount(double percentage) {
              return productPrice -= (productPrice * (percentage / 100));
       }

}

public class Fouteen {
       public static void main(String[] args) {
              Product product = new Product();
              product.setProductName("Charger");
              product.setProductCode("QWERTY123");
              product.setProductPrice(800);

              System.out.println("Product Name: " + product.getProductName());
              System.out.println("Product Code: " + product.getProductCode());
              System.out.println("Product Price: " + product.getProductPrice());
              System.out.println("Product Price after discount: " + product.applyDiscount(10));
       }
}
