/*
 * Q14. Employee and Manager Inheritance
 * Question: Create a parent class Employee with name and basic salary. Create a child class Manager with bonus. Calculate and display the manager's total salary.
 */

class Employee {
    String name;
    double basicSalary;

    Employee(String name, double basicSalary) {
        this.name = name;
        this.basicSalary = basicSalary;
    }
}

class Manager extends Employee {
    double bonus;

    Manager(String name, double basicSalary, double bonus) {
        super(name, basicSalary);
        this.bonus = bonus;
    }

    void display() {
        System.out.println("Name = " + name);
        System.out.println("Basic Salary = " + basicSalary);
        System.out.println("Bonus = " + bonus);
        System.out.println("Total Salary = " + (basicSalary + bonus));
    }

    public static void main(String[] args) {
        Manager m = new Manager("Amit", 30000, 5000);
        m.display();
    }
}
