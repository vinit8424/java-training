package Day5;

class Vehicle {
    protected String brand;
    protected int speed;

    public Vehicle(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    public void displayInfo() {
        System.out.println("Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}

class Car extends Vehicle {
    private int doors;

    public Car(String brand, int speed, int doors) {
        super(brand, speed);
        this.doors = doors;
    }

    public void honk() {
        System.out.println(brand + " car (" + doors + " doors) honks: Beep! Beep!");
    }
}

class Bike extends Vehicle {
    private boolean hasGear;

    public Bike(String brand, int speed, boolean hasGear) {
        super(brand, speed);
        this.hasGear = hasGear;
    }

    public void ringBell() {
        String gearStatus = hasGear ? "geared" : "gearless";
        System.out.println(brand + " " + gearStatus + " bike rings bell: Ring! Ring!");
    }
}

public class vehicle {
    public static void main(String[] args) {
        Car car = new Car("Toyota", 120, 4);
        car.displayInfo();
        car.honk();

        System.out.println();

        Bike bike = new Bike("Yamaha", 65, true);
        bike.displayInfo();
        bike.ringBell();
    }
}