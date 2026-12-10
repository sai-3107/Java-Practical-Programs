/*
 * Q11. String Palindrome
 * Question: Write a Java program to check whether a string is a Palindrome or not.
 */

import java.util.Scanner;

class StringPalindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String text = sc.nextLine();
        String reversed = "";

        for (int i = text.length() - 1; i >= 0; i--) {
            reversed += text.charAt(i);
        }

        if (text.equalsIgnoreCase(reversed)) {
            System.out.println("Palindrome string");
        } else {
            System.out.println("Not a palindrome string");
        }
        sc.close();
    }
}
