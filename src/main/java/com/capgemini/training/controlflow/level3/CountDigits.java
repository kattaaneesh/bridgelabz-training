package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class CountDigits {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get integer from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Initialize count and temporary number
        int count = 0;
        int tempNumber = number;

        // Handle zero separately
        if (tempNumber == 0) {
            count = 1;
        } else {
            // Convert negative number to positive safely
            long remainingNumber = Math.abs((long) tempNumber);

            // Count digits using while loop
            while (remainingNumber != 0) {
                remainingNumber = remainingNumber / 10;
                count++;
            }
        }

        // Display digit count
        System.out.println("Number of digits = " + count);

        input.close();
    }
}