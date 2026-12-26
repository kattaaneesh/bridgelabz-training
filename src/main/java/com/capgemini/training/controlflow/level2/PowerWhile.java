package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number and power
        System.out.print("Enter number: ");
        int number = input.nextInt();

        System.out.print("Enter power: ");
        int power = input.nextInt();

        // Check valid power
        if (power >= 0) {
            // Initialize result and counter
            long result = 1;
            int counter = 0;

            // Calculate power using while loop
            while (counter < power) {
                result *= number;
                counter++;
            }

            // Display result
            System.out.println(number + " raised to power "
                    + power + " = " + result);
        } else {
            System.out.println("Power must be non-negative.");
        }

        input.close();
    }
}