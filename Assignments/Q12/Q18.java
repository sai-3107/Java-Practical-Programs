/*
 * Q18. Count Occurrences of a String in Myfile.txt
 * Question: Write a program to find the total number of occurrences of a particular string in the file Myfile.txt. Accept the string from the console. Use BufferedReader and FileReader classes.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;

class StringOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;

        System.out.print("Enter the string to search: ");
        String target = sc.nextLine();

        try (BufferedReader br = new BufferedReader(new FileReader("Myfile.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                int index = 0;
                while ((index = line.indexOf(target, index)) != -1) {
                    count++;
                    index += target.length();
                }
            }
            System.out.println("Occurrences = " + count);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        sc.close();
    }
}
