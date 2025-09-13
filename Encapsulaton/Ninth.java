// 9. Write a Java program to create a class called Smartphone with private instance variables brand, model, and storageCapacity. Provide public getter and setter methods to access and modify these variables. Add a method called increaseStorage() that takes an integer value and increases the storageCapacity by that value.

class Smartphone {
       private String brand;
       private String model;
       private int storageCapacity;

       public void setBrand(String brand) {
              this.brand = brand;
       }

       public void setModel(String model) {
              this.model = model;
       }

       public void setStorageCapacity(int storageCapacity) {
              this.storageCapacity = storageCapacity;
       }

       public String getBrand() {
              return brand;
       }

       public String getModel() {
              return model;
       }

       public int getStorageCapacity() {
              return storageCapacity;
       }

       public int increaseStorage(int increaseStorage) {
              return storageCapacity + increaseStorage;
       }
}

public class Ninth {
       public static void main(String[] args) {
              Smartphone smartphone = new Smartphone();
              smartphone.setBrand("Samsung");
              smartphone.setModel("S22 Ultra");
              smartphone.setStorageCapacity(256);

              System.out.println("Smartphone Brand: " + smartphone.getBrand());
              System.out.println("Smartphone Model: " + smartphone.getModel());
              System.out.println("Smartphone Storage: " + smartphone.getStorageCapacity() + "GB");
              System.out.println("Smartphone Storage after increases: " + smartphone.increaseStorage(256) + "GB");
       }
}
