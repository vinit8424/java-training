package Day5;

public class Hierarchical {

}

class Shape {
    void describe() {
        System.out.println("I am a shape");
    }
}

class circle extends Shape {
    void drawCircle() {
        System.out.println("Drawing circle");
    }
}

class Rectangle extends Shape {
    void drawRectangle() {
        System.out.println("Drawing rectangle");
    }
}
