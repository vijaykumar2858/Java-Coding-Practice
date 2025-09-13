// 6. Write a Java program to create a class called Car with private instance variables company_name, model_name, year, and mileage. Provide public getter and setter methods to access and modify the company_name, model_name, and year variables. However, only provide a getter method for the mileage variable.

class Car {
       private String companyName;
       private String modelName;
       private int year;
       private double mileage;

       public Car(double milege) {
              this.mileage = milege;
       }

       public void setCompanyName(String companyName) {
              this.companyName = companyName;
       }

       public void setModelName(String modelName) {
              this.modelName = modelName;
       }

       public void setYear(int year) {
              this.year = year;
       }

       public String getCompanyName() {
              return companyName;
       }

       public String getModelName() {
              return modelName;
       }

       public int getYear() {
              return year;
       }

       public double getMilege() {
              return mileage;
       }
}

public class Sixth {
       public static void main(String[] args) {
              Car car = new Car(80);
              car.setCompanyName("Hyndai");
              car.setModelName("Creta");
              car.setYear(2025);

              System.out.println("Car Company name: " + car.getCompanyName());
              System.out.println("Car Model name: " + car.getModelName());
              System.out.println("Car Manufacture year: " + car.getYear());
              System.out.println("Car Milege: " + car.getMilege() + "km/h");
       }
}
