
class Employee {
    int id;
    String name;
    double basicSalary;

    Employee() {
        System.out.println("Employee Default Constructor");
    }

    Employee(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.basicSalary = salary;
    }

    void display() {
        System.out.println("Employee ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Basic Salary: " + basicSalary);
    }
}

class Manager extends Employee {
    double bonusPercentage;
    int teamSize;

    Manager() {
        super();
        System.out.println("Manager Default Constructor");
    }

    Manager(int id, String name, double salary,
            double bonus, int teamSize) {
        super(id, name, salary);
        this.bonusPercentage = bonus;
        this.teamSize = teamSize;
    }

    double totalSalary() {
        return basicSalary + basicSalary * bonusPercentage / 100;
    }

    void display() {
        super.display();
        System.out.println("Bonus: " + bonusPercentage + "%");
        System.out.println("Team Size: " + teamSize);
        System.out.println("Total Salary: " + totalSalary());
    }
}

public class EmployeePayroll {
    public static void main(String[] args) {
        Manager m1 = new Manager(101, "Arun", 50000, 20, 5);
        Manager m2 = new Manager();

        System.out.println("\nManager 1 Details:");
        m1.display();

        System.out.println("\nManager 2 Details:");
        m2.display();
    }
}
