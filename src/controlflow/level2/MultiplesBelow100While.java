package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class MultiplesBelow100While {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number below 100: ");
        int number = input.nextInt();

        // Check valid number
        if (number > 0 && number < 100) {
            // Display multiples using while loop
            int counter = number;

            while (counter < 100) {
                System.out.println(counter);
                counter += number;
            }
        } else {
            System.out.println("Enter a number between 1 and 99.");
        }

        input.close();
    }
}