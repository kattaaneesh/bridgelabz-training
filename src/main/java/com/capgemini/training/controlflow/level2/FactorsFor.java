package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class FactorsFor {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check positive integer
        if (number > 0) {
            // Find factors using for loop
            System.out.println("Factors of " + number + ":");

            for (int counter = 1; counter < number; counter++) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
            }
        } else {
            System.out.println("Enter a positive integer.");
        }

        input.close();
    }
}