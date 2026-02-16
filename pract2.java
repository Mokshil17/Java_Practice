import java.util.*;

public class pract2 {
    static class Car {
        String make = "";
        String model = "";
        int year;
        double fuelCapacity;

        public Car(){
            
        }

        // Constructor with parameters
        public Car(String make, String model, int year, double fuelCapacity) {
            this.make = make;
            this.model = model;
            this.year = year;
            this.fuelCapacity = fuelCapacity;
        }

        public void printDetails() {
            System.out.println("Car Details:");
            System.out.println("Make: " + make);
            System.out.println("Model: " + model);
            System.out.println("Year: " + year);
            System.out.println("Fuel Capacity: " + fuelCapacity);
        }
    }

    public static void main(String[] args) {
        Scanner s = new Scanner(System.in);
        System.out.println("Enter the make, model, year, and fuel capacity of the car:");
        String make = s.next();
        String model = s.next();
        int year = s.nextInt();
        double fuelCapacity = s.nextDouble();

        Car car = new Car(make, model, year, fuelCapacity);
        car.printDetails();

        s.close();
    }
}