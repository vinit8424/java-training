package Day5;

public class Overriding {
    public static void main(String[] args) {
        Derived obj = new Derived();
        obj.display();
    }
}

class Base {
    void display() {
        System.out.println("Inside base display");
    }
}

class Derived extends Base {
    void display() {
        System.out.println("Inside derived display");
    }
}