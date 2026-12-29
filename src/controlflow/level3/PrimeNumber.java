package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class PrimeNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize prime status
        boolean isPrime = true;

        // Check whether number is greater than 1
        if (number <= 1) {
            isPrime = false;
        } else {
            // Check divisibility using loop
            for (int counter = 2; counter < number; counter++) {
                if (number % counter == 0) {
                    isPrime = false;
                    break;
                }
            }
        }

        // Display result
        if (isPrime) {
            System.out.println(number + " is a Prime Number");
        } else {
            System.out.println(number + " is not a Prime Number");
        }

        input.close();
    }
}