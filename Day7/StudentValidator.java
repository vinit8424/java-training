package Day7;

import java.util.Scanner;

public class StudentValidator {
    static String collegeName = "Greenwood Valley College";
    static String configMessage;

    static {
        configMessage = "Validation rules active: rollNumber > 0, 0 <= marks <= 100";
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println(configMessage);
        System.out.println("College: " + collegeName);

        System.out.print("Enter student full name: ");
        String studentName = scanner.nextLine();

        int rollNumber;
        while (true) {
            System.out.print("Enter roll number: ");
            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please enter a whole number.");
                scanner.next();
                continue;
            }
            rollNumber = scanner.nextInt();
            if (rollNumber > 0) {
                break;
            }
            System.out.println("Roll number must be greater than 0. Try again.");
        }

        double marks;
        while (true) {
            System.out.print("Enter marks (0 to 100): ");
            if (!scanner.hasNextDouble()) {
                System.out.println("Invalid input. Please enter a numeric value.");
                scanner.next();
                continue;
            }
            marks = scanner.nextDouble();
            if (marks >= 0 && marks <= 100) {
                break;
            }
            System.out.println("Marks must be between 0 and 100. Try again.");
        }

        System.out.println("\n--- Validated Student Record ---");
        System.out.println("College     : " + collegeName);
        System.out.println("Student Name: " + studentName);
        System.out.println("Roll Number : " + rollNumber);
        System.out.println("Marks       : " + marks);

        scanner.close();
    }
}