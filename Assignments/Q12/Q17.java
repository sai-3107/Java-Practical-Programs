/*
 * Q17. NoBallException in a Cricket Over
 * Question: Write a program to accept runs scored in one over of a cricket match. If no run is scored, enter zero. Enter -1 if the umpire declares a No Ball and count one extra run. In this case, fire a user-defined exception NoBallException. Display the total runs scored in an over.
 */

import java.util.Scanner;

class NoBallException extends Exception {
    NoBallException(String message) {
        super(message);
    }
}

class CricketOver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;

        for (int ball = 1; ball <= 6; ball++) {
            System.out.print("Enter runs for ball " + ball + " (use -1 for No Ball): ");
            int runs = sc.nextInt();

            if (runs == -1) {
                try {
                    throw new NoBallException("No Ball! Extra 1 run added.");
                } catch (NoBallException e) {
                    System.out.println(e.getMessage());
                    total += 1;
                    ball--; // No Ball does not count as a legal ball
                }
            } else if (runs >= 0) {
                total += runs;
            } else {
                System.out.println("Invalid input; enter 0 or a positive number.");
                ball--;
            }
        }

        System.out.println("Total runs in the over = " + total);
        sc.close();
    }
}
