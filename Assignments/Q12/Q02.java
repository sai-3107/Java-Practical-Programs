/*
 * Q2. Factorial of a Number
 * Question: Design a class named Factorial to calculate the factorial of a given number. Write a Java program to implement the class and display the factorial.
 */

import java.util.Scanner;

class Factorial {
    int number;

    long calculateFactorial() {
        long fact = 1;
        for (int i = 1; i <= number; i++) {
            fact *= i;
        }
        return fact;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Factorial f = new Factorial();

        System.out.print("Enter a non-negative number (0-20): ");
        f.number = sc.nextInt();

        if (f.number < 0 || f.number > 20) {
            System.out.println("Please enter a number from 0 to 20.");
        } else {
            System.out.println("Factorial = " + f.calculateFactorial());
        }
        sc.close();
    }
}
