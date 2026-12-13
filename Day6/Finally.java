package Day6;

public class Finally {
    public static void main(String[] args) {
        try {
            System.out.println("opening operation");
            int answer = 10 / 2;
            System.out.println(answer);
        } catch (ArithmeticException e) {
            System.out.println("Calculatin failed");
        } finally {
            System.out.println("Cleanup step");
        }
    }
}
