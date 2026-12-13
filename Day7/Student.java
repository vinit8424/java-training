package Day7;

public class Student {
    static String collegeName = "Greenwood Valley College";
    String studentName;

    public Student(String studentName) {
        this.studentName = studentName;
    }

    public void displayInfo() {
        System.out.println("Student: " + studentName + " | College: " + collegeName);
    }

    public static void main(String[] args) {
        Student s1 = new Student("Aarav Sharma");
        Student s2 = new Student("Meera Nair");
        Student s3 = new Student("Rohan Kulkarni");

        System.out.println("--- Initial State ---");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();

        s2.studentName = "Meera Menon";

        Student.collegeName = "National Institute of Technology";

        System.out.println("\n--- After Updates ---");
        s1.displayInfo();
        s2.displayInfo();
        s3.displayInfo();
    }
}