package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class PowerFor {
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
            // Calculate power using for loop
            long result = 1;

            for (int counter = 1; counter <= power; counter++) {
                result *= number;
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