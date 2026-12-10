/*
 * Q25. Employee File Management System
 * Question: Design and implement an Employee File Management System. Create an Employee class containing employee ID, name, department, and salary. Use FileOutputStream and FileInputStream to store and retrieve employee data. Handle predefined and file-related exceptions using appropriate try-catch blocks.
 */

import java.io.*;
import java.util.Scanner;

class EmployeeFile {
    int id;
    String name;
    String department;
    double salary;

    EmployeeFile(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }
}

class EmployeeFileManagement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter employee ID: ");
            int id = Integer.parseInt(sc.nextLine());

            System.out.print("Enter name: ");
            String name = sc.nextLine();

            System.out.print("Enter department: ");
            String department = sc.nextLine();

            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(sc.nextLine());

            EmployeeFile e = new EmployeeFile(id, name, department, salary);

            try (DataOutputStream out = new DataOutputStream(
                    new FileOutputStream("employee.dat"))) {
                out.writeInt(e.id);
                out.writeUTF(e.name);
                out.writeUTF(e.department);
                out.writeDouble(e.salary);
            }

            try (DataInputStream in = new DataInputStream(
                    new FileInputStream("employee.dat"))) {
                System.out.println("\nEmployee Details Read From File");
                System.out.println("ID = " + in.readInt());
                System.out.println("Name = " + in.readUTF());
                System.out.println("Department = " + in.readUTF());
                System.out.println("Salary = " + in.readDouble());
            }
        } catch (NumberFormatException e) {
            System.out.println("Invalid number entered.");
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
