public class calcu {
    public static void main(String[] args) {
        int a = 10;
        int b = 20;
        int choice = 2;
        switch (choice) {
            case 1:
                System.out.println(a + b);
                break;
            case 2:
                System.out.println(a - b);
                break;
            case 3:
                System.out.println(a * b);
                break;
            case 4:
                System.out.println(a / b);
                break;
            case 5:
                System.out.println("invalide choice");
        }
    }
}
