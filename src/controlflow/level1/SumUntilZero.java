package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SumUntilZero {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Initialize total and get first input
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double number = input.nextDouble();

        // Add numbers until zero is entered
        while (number != 0) {
            total += number;
            System.out.print("Enter a number (0 to stop): ");
            number = input.nextDouble();
        }

        // Display total
        System.out.println("Total sum = " + total);

        input.close();
    }
}