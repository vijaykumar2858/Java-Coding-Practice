// 10. Write a Java program to create a class called Desktop with private instance variables brand, processor, and ramSize. Provide public getter and setter methods to access and modify these variables. Add a method called upgradeRam() that takes an integer value and increases the ramSize by that value.

class Desktop {
       private String brand;
       private String processer;
       private int ramSize;

       public void setBrand(String brand) {
              this.brand = brand;
       }

       public void setProcesser(String processer) {
              this.processer = processer;
       }

       public void setRamSize(int ramSize) {
              this.ramSize = ramSize;
       }

       public String getBrand() {
              return brand;
       }

       public String getProcesser() {
              return processer;
       }

       public int getRamSize() {
              return ramSize;
       }

       public int upgradeRam(int increaseRam) {
              return ramSize + increaseRam;
       }

}

public class Tenth {
       public static void main(String[] args) {
              Desktop desktop = new Desktop();
              desktop.setBrand("HP");
              desktop.setProcesser("Intel Core i7");
              desktop.setRamSize(256);

              System.out.println("Desktop Brand: " + desktop.getBrand());
              System.out.println("Desktop Processer: " + desktop.getProcesser());
              System.out.println("Desktop Ramsize: " + desktop.getRamSize() + "GB");
              System.out.println("Desktop Ramsize after upgraded: " + desktop.upgradeRam(256) + "GB");
       }
}
