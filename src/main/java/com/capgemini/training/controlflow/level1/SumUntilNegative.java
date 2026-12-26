package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SumUntilNegative {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize total
        double total = 0.0;

        // Read numbers until zero or negative is entered
        while (true) {
            System.out.print("Enter a number: ");
            double number = input.nextDouble();

            // Stop loop when number is zero or negative
            if (number <= 0) {
                break;
            }

            // Add positive number to total
            total += number;
        }

        // Display total
        System.out.println("Total sum = " + total);

        input.close();
    }
}