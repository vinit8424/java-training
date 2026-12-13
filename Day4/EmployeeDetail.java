package Day4;

class Employee {
    String name;
    double salary;

    Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }

    void displayDetails() {
        System.out.println("Employee Name: " + name);
        System.out.println("Salary: " + salary);
        System.out.println("----------------------");
    }
}

public class EmployeeDetail {
    public static void main(String[] args) {
        // Creating two Employee objects
        Employee emp1 = new Employee("Rohan", 55000.0);
        Employee emp2 = new Employee("Sneha", 68000.0);

        emp1.displayDetails();
        emp2.displayDetails();
    }
}