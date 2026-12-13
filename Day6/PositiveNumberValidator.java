package Day6;

public class PositiveNumberValidator {

    public static void checkPositive(int number) {
        if (number <= 0) {
            throw new IllegalArgumentException("Number must be greater than 0! Got: " + number);
        }
        System.out.println("Valid positive number: " + number);
    }

    public static void main(String[] args) {
        checkPositive(5); // Works fine

        try {
            checkPositive(0); // Throws error
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}