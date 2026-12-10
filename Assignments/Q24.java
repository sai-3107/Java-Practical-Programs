/*
 * Q24. Login Validation with Custom Exception
 * Question: Design a login application that validates username and password. Create a custom exception InvalidLoginException and use throw and throws to handle invalid login attempts.
 */

import java.util.Scanner;

class InvalidLoginException extends Exception {
    InvalidLoginException(String message) {
        super(message);
    }
}

class LoginApp {
    static void validate(String username, String password)
            throws InvalidLoginException {
        if (!username.equals("admin") || !password.equals("java123")) {
            throw new InvalidLoginException("Invalid username or password.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter username: ");
        String username = sc.nextLine();
        System.out.print("Enter password: ");
        String password = sc.nextLine();

        try {
            validate(username, password);
            System.out.println("Login successful.");
        } catch (InvalidLoginException e) {
            System.out.println(e.getMessage());
        }
        sc.close();
    }
}
