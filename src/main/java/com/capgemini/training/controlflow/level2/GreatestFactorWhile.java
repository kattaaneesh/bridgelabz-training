package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number greater than 1: ");
        int number = input.nextInt();

        // Check valid number
        if (number > 1) {
            // Initialize greatest factor and counter
            int greatestFactor = 1;
            int counter = number - 1;

            // Find greatest factor using while loop
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }

                counter--;
            }

            // Display greatest factor
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1.");
        }

        input.close();
    }
}