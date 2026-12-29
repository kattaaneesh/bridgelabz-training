package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number greater than 1: ");
        int number = input.nextInt();

        // Check valid number
        if (number > 1) {
            // Initialize greatest factor
            int greatestFactor = 1;

            // Search factors from number minus one
            for (int counter = number - 1; counter >= 1; counter--) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
            }

            // Display greatest factor
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1.");
        }

        input.close();
    }
}