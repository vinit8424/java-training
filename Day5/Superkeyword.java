package Day5;

public class Superkeyword {
    public static void main(String[] args) {
        Derived obj = new Derived(10, 20, 30, 40);
        obj.display();
    }
}

class Base {
    Base() {
        System.out.println("Inside Base Default Constructor");
    }

    Base(int x, int y) {
        System.out.println("Inside Base Parameterised Constructor");
    }

    void display() {
        System.out.println("Inside Display");
    }
}

class Derived extends Base {
    Derived() {
        System.out.println("Inside Derived Default construction");
    }

    Derived(int x, int y, int a, int b) {
        super(a, b);
        System.out.println("Inside Derived Parameterised construction");
    }

    void display() {
        super.display();
        System.out.println("Inside DErived Display");
    }
}
