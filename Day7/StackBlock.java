package Day7;

public class StackBlock {
    static String collegeName = "Greenwood Valley College";
    static String configMessage;
    String studentName;

    static {
        configMessage = "Student Portal Config Loaded [v1.0]";
        System.out.println("[Static Block] " + configMessage);
    }

    public StackBlock(String studentName) {
        this.studentName = studentName;
    }

    public void displayInfo() {
        System.out.println("Student: " + studentName + " | College: " + collegeName + " | " + configMessage);
    }

    public static void main(String[] args) {
        System.out.println("[Main Started]");

        Student s1 = new Student("Aarav Sharma");
        Student s2 = new Student("Meera Nair");
        Student s3 = new Student("Rohan Kulkarni");

        System.out.println("\n--- Initial State ---");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        s2.studentName = "Meera Menon";
        StackBlock.collegeName = "National Institute of Technology";
        StackBlock.configMessage = "Student Portal Config Updated [v1.1]";

        System.out.println("\n--- After Updates ---");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}