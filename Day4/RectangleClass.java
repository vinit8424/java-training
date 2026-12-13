package Day4;

class Rectangle {
    double length;
    double breadth;

    Rectangle(double length, double breadth) {
        this.length = length;
        this.breadth = breadth;
    }

    double calculateArea() {
        return length * breadth;
    }

    double calculatePerimeter() {
        return 2 * (length + breadth);
    }

    void displayDetails() {
        System.out.println("Length: " + length);
        System.out.println("Breadth: " + breadth);
        System.out.println("Area: " + calculateArea());
        System.out.println("Perimeter: " + calculatePerimeter());
        System.out.println("------------------------");
    }
}

public class RectangleClass {
    public static void main(String[] args) {

        Rectangle rect1 = new Rectangle(10.0, 5.0);
        Rectangle rect2 = new Rectangle(7.5, 4.0);

        rect1.displayDetails();
        rect2.displayDetails();
    }
}