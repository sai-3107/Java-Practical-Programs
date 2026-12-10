/*
 * Q16. Interface to Calculate Student Result
 * Question: Write a program to define an interface CalculateResult with methods calculateTotal(), calculatePercentage(), and calculateGrade(). Implement it in a Student class. Create a Student object and display total marks, percentage, and grade.
 */

interface CalculateResult {
    void calculateTotal();
    void calculatePercentage();
    void calculateGrade();
}

class Student implements CalculateResult {
    int m1 = 80, m2 = 75, m3 = 90;
    int total;
    double percentage;
    String grade;

    public void calculateTotal() {
        total = m1 + m2 + m3;
    }

    public void calculatePercentage() {
        percentage = total / 3.0;
    }

    public void calculateGrade() {
        if (percentage >= 75) grade = "Distinction";
        else if (percentage >= 60) grade = "First Class";
        else if (percentage >= 40) grade = "Pass";
        else grade = "Fail";
    }

    void display() {
        System.out.println("Total Marks = " + total);
        System.out.println("Percentage = " + percentage + "%");
        System.out.println("Grade = " + grade);
    }

    public static void main(String[] args) {
        Student s = new Student();
        s.calculateTotal();
        s.calculatePercentage();
        s.calculateGrade();
        s.display();
    }
}
