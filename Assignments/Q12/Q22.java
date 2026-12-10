/*
 * Q22. Employee Payroll Using Interfaces
 * Question: Design a Java application for an Employee Payroll System using interfaces. Create an interface Payroll containing methods to calculate salary, tax, and net salary. Implement the interface in PermanentEmployee, ContractEmployee, and PartTimeEmployee classes. Use an interface reference to demonstrate runtime polymorphism and display payroll details.
 */

interface Payroll {
    double calculateSalary();
    double calculateTax();
    double calculateNetSalary();
}

class PermanentEmployee implements Payroll {
    public double calculateSalary() { return 50000; }
    public double calculateTax() { return calculateSalary() * 0.10; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

class ContractEmployee implements Payroll {
    public double calculateSalary() { return 30000; }
    public double calculateTax() { return calculateSalary() * 0.05; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

class PartTimeEmployee implements Payroll {
    public double calculateSalary() { return 15000; }
    public double calculateTax() { return calculateSalary() * 0.02; }
    public double calculateNetSalary() { return calculateSalary() - calculateTax(); }
}

class PayrollDemo {
    static void display(Payroll p) {
        System.out.println("Salary = " + p.calculateSalary());
        System.out.println("Tax = " + p.calculateTax());
        System.out.println("Net Salary = " + p.calculateNetSalary());
        System.out.println();
    }

    public static void main(String[] args) {
        Payroll p;

        System.out.println("Permanent Employee");
        p = new PermanentEmployee();
        display(p);

        System.out.println("Contract Employee");
        p = new ContractEmployee();
        display(p);

        System.out.println("Part-Time Employee");
        p = new PartTimeEmployee();
        display(p);
    }
}
