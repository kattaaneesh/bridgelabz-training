package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class AbundantNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize divisor sum
        int sum = 0;

        // Check positive number
        if (number > 0) {
            // Find proper divisors using for loop
            for (int counter = 1; counter < number; counter++) {
                if (number % counter == 0) {
                    sum += counter;
                }
            }

            // Check abundant number
            if (sum > number) {
                System.out.println(number
                        + " is an Abundant Number");
            } else {
                System.out.println(number
                        + " is not an Abundant Number");
            }

            // Display sum of proper divisors
            System.out.println("Sum of divisors = " + sum);
        } else {
            System.out.println("Enter a positive number.");
        }

        input.close();
    }
}