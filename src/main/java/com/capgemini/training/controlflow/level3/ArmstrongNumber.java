package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class ArmstrongNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize variables
        int originalNumber = number;
        int tempNumber = number;
        int sum = 0;

        // Check for non-negative number
        if (number >= 0) {
            // Extract digits and calculate sum of cubes
            while (tempNumber != 0) {
                int digit = tempNumber % 10;
                int cube = digit * digit * digit;

                // Add cube to sum
                sum += cube;

                // Remove last digit
                tempNumber = tempNumber / 10;
            }

            // Check Armstrong number
            if (sum == originalNumber) {
                System.out.println(originalNumber
                        + " is an Armstrong Number");
            } else {
                System.out.println(originalNumber
                        + " is not an Armstrong Number");
            }
        } else {
            System.out.println("Enter a non-negative number.");
        }

        input.close();
    }
}