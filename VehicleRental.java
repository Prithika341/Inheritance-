
class Vehicle {
    String regNo, brand;
    double rent;

    Vehicle() {
        System.out.println("Vehicle Default Constructor");
    }

    Vehicle(String regNo, String brand, double rent) {
        this.regNo = regNo;
        this.brand = brand;
        this.rent = rent;
        System.out.println("Vehicle Parameterized Constructor");
    }

    Vehicle(Vehicle v) {
        this(v.regNo, v.brand, v.rent);
        System.out.println("Vehicle Copy Constructor");
    }
}

class Car extends Vehicle {
    int seats;
    boolean ac;

    Car() {
        super();
        System.out.println("Car Default Constructor");
    }

    Car(String regNo, String brand, double rent,
        int seats, boolean ac) {
        super(regNo, brand, rent);
        this.seats = seats;
        this.ac = ac;
        System.out.println("Car Parameterized Constructor");
    }

    Car(Car c) {
        super(c);
        seats = c.seats;
        ac = c.ac;
        System.out.println("Car Copy Constructor");
    }

    double calculateRent(int days) {
        double total = rent * days;
        if (ac) {
            total += total * 0.10;
        }
        return total;
    }

    void display() {
        System.out.println("Registration: " + regNo);
        System.out.println("Brand: " + brand);
        System.out.println("Seats: " + seats);
        System.out.println("AC: " + ac);
        System.out.println("Rent: " + calculateRent(5));
    }
}

public class VehicleRental {
    public static void main(String[] args) {
        Car c1 = new Car("TN60AB1234", "Toyota", 2000, 5, true);

        System.out.println("\nCopying Car:");
        Car c2 = new Car(c1);

        System.out.println("\nCar Details:");
        c2.display();

        Car c3 = new Car();
    }
}

/*
Vehicle constructor runs first because super()
initializes the parent before the child constructor.
*/
