package Day4;

class Rectangle {
    double length;
    double breadth;

    Rectangle() {
        this(1.0, 1.0);
    }

    // Single parameter constructor
    Rectangle(double side) {
        this(side, side);
    }

    // Two parameter constructor
    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    // Method to calculate area
    double calculateArea() {
        return length * breadth;
    }
}

public class RectangleDemo {
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle();
        Rectangle r2 = new Rectangle(5);
        Rectangle r3 = new Rectangle(4, 6);

        System.out.println("Area of Rectangle 1: " + r1.calculateArea());
        System.out.println("Area of Rectangle 2: " + r2.calculateArea());
        System.out.println("Area of Rectangle 3: " + r3.calculateArea());
    }
}