package Day5;

class Person {
    protected String name;
    protected int age;

    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

class Employee extends Person {
    protected String id;
    protected double salary;

    Employee(String name, int age, String id, double salary) {
        super(name, age);
        this.id = id;
        this.salary = salary;
    }

    @Override
    void display() {
        super.display();
        System.out.println("ID: " + id + ", Salary: " + salary);
    }
}

class Manager extends Employee {
    private String dept;

    Manager(String name, int age, String id, double salary, String dept) {
        super(name, age, id, salary);
        this.dept = dept;
    }

    @Override
    void display() {
        super.display();
        System.out.println("Department: " + dept);
    }
}

public class Multilevel {
    public static void main(String[] args) {
        new Manager("Priya", 34, "M101", 95000, "IT").display();
    }
}