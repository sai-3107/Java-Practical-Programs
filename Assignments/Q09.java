/*
 * Q9. Multiplication of Array Elements
 * Question: Write a Java program to accept elements from the user and find the multiplication of all elements in an array.
 */

import java.util.Scanner;

class ArrayMultiplication {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter array size: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Array size must be positive.");
            sc.close();
            return;
        }

        int[] a = new int[n];
        long product = 1;

        for (int i = 0; i < n; i++) {
            System.out.print("Enter element " + (i + 1) + ": ");
            a[i] = sc.nextInt();
            product *= a[i];
        }

        System.out.println("Multiplication of elements = " + product);
        sc.close();
    }
}
