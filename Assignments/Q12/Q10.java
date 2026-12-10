/*
 * Q10. Area of a Circle Using a Class
 * Question: Create a class which has variable pi as a constant, r as radius, and a as area. Use method cal_area() for calculating area and display() for displaying area.
 */

import java.util.Scanner;

class Circle {
    final double pi = 3.14159;
    double r, a;

    void cal_area() {
        a = pi * r * r;
    }

    void display() {
        System.out.println("Area of circle = " + a);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circle c = new Circle();

        System.out.print("Enter radius: ");
        c.r = sc.nextDouble();

        c.cal_area();
        c.display();
        sc.close();
    }
}
