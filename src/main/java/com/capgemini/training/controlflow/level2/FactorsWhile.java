package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check positive integer
        if (number > 0) {
            // Find factors using while loop
            int counter = 1;

            System.out.println("Factors of " + number + ":");

            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }

                counter++;
            }
        } else {
            System.out.println("Enter a positive integer.");
        }

        input.close();
    }
}