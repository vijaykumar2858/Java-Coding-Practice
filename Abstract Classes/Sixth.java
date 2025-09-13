// 6. Write a Java program to create an abstract class Shape3D with abstract methods calculateVolume() and calculateSurfaceArea(). Create subclasses Sphere and Cube that extend the Shape3D class and implement the respective methods to calculate the volume and surface area of each shape

abstract class Shape3D {
       public abstract double calculateVolume();

       public abstract double calculateSurfaceArea();
}

class Sphere extends Shape3D {
       private double radius;

       public Sphere(double radius) {
              this.radius = radius;
       }

       public double calculateVolume() {
              double volume = ((4.0 / 3.0) * Math.PI * Math.pow(radius, 3));
              return volume;
       }

       public double calculateSurfaceArea() {
              double surfaceArea = 4 * Math.PI * Math.pow(radius, 2);
              return surfaceArea;
       }
}

class Cube extends Shape3D {
       private double side;

       public Cube(double side) {
              this.side = side;
       }

       public double calculateVolume() {
              return Math.pow(side, 3);
       }

       public double calculateSurfaceArea() {
              return 6 * side * side;
       }
}

public class Sixth {
       public static void main(String[] args) {
              Sphere sphere = new Sphere(5);
              Cube cube = new Cube(5);
              System.out.println("Surface area of sphere: " + sphere.calculateSurfaceArea());
              System.out.println("Volume of sphere: " + sphere.calculateVolume());
              System.out.println();

              System.out.println("Surface area of cube: " + cube.calculateSurfaceArea());
              System.out.println("Volume of cube: " + cube.calculateVolume());
       }
}
