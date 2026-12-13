package Day7;

import java.util.Scanner;

public class StudentInput {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter full name: ");
        String fullName = scanner.nextLine();

        System.out.print("Enter roll number: ");
        int rollNumber = scanner.nextInt();

        System.out.print("Enter marks: ");
        double marks = scanner.nextDouble();

        System.out.println("\n--- Student Details ---");
        System.out.println("Full Name  : " + fullName);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Marks      : " + marks);

        scanner.close();
    }
}