package Day7;

class Demo1 {
    static {
        System.out.println("1. static block");
    }
    {
        System.out.println("2. Instance block");
    }

    Demo1() {
        System.out.println("constructor");
    }
}

public class Demo {
    public static void main(String[] args) {
        System.out.println("Main starts");
        new Demo();
    }
}
