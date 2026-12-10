/*
 * Q1. Sum of Digits
 * Question: Design a class Sum that accepts a number and calculates the sum of its digits. Write a Java program to implement the class and display the result.
 */

import java.util.Scanner;

class Sum {
    int number;

    void getNumber(int n) {
        number = n;
    }

    int calculateSum() {
        int n = Math.abs(number);
        int sum = 0;

        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sum s = new Sum();

        System.out.print("Enter a number: ");
        s.getNumber(sc.nextInt());

        System.out.println("Sum of digits = " + s.calculateSum());
        sc.close();
    }
}
