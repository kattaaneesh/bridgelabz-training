package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class FactorialFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check valid factorial input
        if (number >= 0) {
            // Calculate factorial using for loop
            long factorial = 1;

            for (int counter = 1; counter <= number; counter++) {
                factorial *= counter;
            }

            // Display factorial
            System.out.println("Factorial = " + factorial);
        } else {
            System.out.println("Enter a non-negative integer.");
        }

        input.close();
    }
}