/*
 * Q3. Positive, Negative or Zero
 * Question: Write a Java program to accept an integer and determine whether it is Positive, Negative, or Zero.
 */

import java.util.Scanner;

class PositiveNegativeZero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        int n = sc.nextInt();

        if (n > 0) {
            System.out.println("Positive number");
        } else if (n < 0) {
            System.out.println("Negative number");
        } else {
            System.out.println("Zero");
        }
        sc.close();
    }
}
