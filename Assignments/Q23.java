/*
 * Q23. Exception Handling for Division and Array Access
 * Question: Design a Java program that accepts two numbers and an array index. Perform division and array access in the same program and handle ArithmeticException, NumberFormatException, and ArrayIndexOutOfBoundsException using appropriate exception-handling mechanisms.
 */

import java.util.Scanner;

class ExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter first number: ");
            int a = Integer.parseInt(sc.nextLine());

            System.out.print("Enter second number: ");
            int b = Integer.parseInt(sc.nextLine());

            System.out.println("Division = " + (a / b));

            int[] arr = {10, 20, 30, 40, 50};
            System.out.print("Enter array index (0-4): ");
            int index = Integer.parseInt(sc.nextLine());

            System.out.println("Array element = " + arr[index]);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range.");
        }

        sc.close();
    }
}
