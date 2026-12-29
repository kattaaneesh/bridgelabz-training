package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check valid factorial input
        if (number >= 0) {
            // Calculate factorial using while loop
            long factorial = 1;
            int counter = 1;

            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            // Display factorial
            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Enter a non-negative integer.");
        }

        input.close();
    }
}