package Day6;

import java.util.Scanner;

public class StringToIntConverter {

    public static int parseOrDefault(String input, int defaultValue) {
        if (input == null) {
            return defaultValue;
        }
        try {
            return Integer.parseInt(input.trim());
        } catch (NumberFormatException e) {
            return defaultValue;
        }
    }

    public static Integer parseOrNull(String input) {
        if (input == null) {
            return null;
        }
        try {
            return Integer.valueOf(input.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        String input = scanner.nextLine();

        int value = parseOrDefault(input, -1);
        System.out.println("Input: " + input + " -> int (default -1): " + value);

        scanner.close();
    }
}