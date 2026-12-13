package Day5;

class Person {
    protected String name;
    protected int age;

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Student extends Person {
    private String rollNumber;
    private String branch;

    public Student(String name, int age, String rollNumber, String branch) {
        super(name, age);
        this.rollNumber = rollNumber;
        this.branch = branch;
    }

    @Override
    public void display() {
        super.display();
        System.out.println("Roll Number: " + rollNumber + ", Branch: " + branch);
    }
}

public class PersonAndStudent {
    public static void main(String[] args) {
        Student student = new Student("Aarav Sharma", 20, "CS104", "Computer Science");
        student.display();
    }
}