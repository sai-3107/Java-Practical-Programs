/*
 * Q21. Student Records Using ArrayList
 * Question: Design a class Student containing roll number, name, and marks. Use an ArrayList to store student objects and implement operations to add, search, update, delete, and display student records.
 */

import java.util.ArrayList;
import java.util.Scanner;

class StudentRecord {
    int rollNo;
    String name;
    double marks;

    StudentRecord(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("Roll No: " + rollNo + ", Name: " + name + ", Marks: " + marks);
    }
}

class StudentArrayList {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<StudentRecord> list = new ArrayList<>();
        int choice;

        do {
            System.out.println("\n1.Add  2.Search  3.Update  4.Delete  5.Display  6.Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Roll number: ");
                    int roll = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Marks: ");
                    double marks = sc.nextDouble();
                    list.add(new StudentRecord(roll, name, marks));
                    System.out.println("Student added.");
                    break;
                case 2:
                    System.out.print("Enter roll number to search: ");
                    int searchRoll = sc.nextInt();
                    boolean found = false;
                    for (StudentRecord s : list) {
                        if (s.rollNo == searchRoll) {
                            s.display();
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Student not found.");
                    break;
                case 3:
                    System.out.print("Enter roll number to update: ");
                    int updateRoll = sc.nextInt();
                    boolean updated = false;
                    for (StudentRecord s : list) {
                        if (s.rollNo == updateRoll) {
                            System.out.print("New marks: ");
                            s.marks = sc.nextDouble();
                            updated = true;
                            System.out.println("Student updated.");
                            break;
                        }
                    }
                    if (!updated) System.out.println("Student not found.");
                    break;
                case 4:
                    System.out.print("Enter roll number to delete: ");
                    int deleteRoll = sc.nextInt();
                    boolean removed = list.removeIf(s -> s.rollNo == deleteRoll);
                    System.out.println(removed ? "Student deleted." : "Student not found.");
                    break;
                case 5:
                    if (list.isEmpty()) System.out.println("No student records.");
                    for (StudentRecord s : list) s.display();
                    break;
                case 6:
                    System.out.println("Exiting.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 6);
        sc.close();
    }
}
