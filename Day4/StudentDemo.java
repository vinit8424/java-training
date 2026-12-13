package Day4;

class Student {
    String name;
    int rollNumber;
    String branch;

    Student(String name, int rollNumber, String branch) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    void displayDetails() {
        System.out.println("Name: " + name);
        System.out.println("Roll Number: " + rollNumber);
        System.out.println("Branch: " + branch);
        System.out.println("--------------------");
    }
}

public class StudentDemo {
    public static void main(String[] args) {
        Student s1 = new Student("Aarav", 101, "Computer Engineering");
        Student s2 = new Student("Meera", 102, "Information Technology");

        s1.displayDetails();
        s2.displayDetails();
    }
}