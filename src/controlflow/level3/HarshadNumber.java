package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class HarshadNumber {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Initialize variables
        int originalNumber = number;
        int tempNumber = number;
        int sum = 0;

        // Check positive number
        if (number > 0) {
            // Calculate sum of digits
            while (tempNumber != 0) {
                int digit = tempNumber % 10;
                sum += digit;
                tempNumber = tempNumber / 10;
            }

            // Check Harshad number
            if (originalNumber % sum == 0) {
                System.out.println(originalNumber
                        + " is a Harshad Number");
            } else {
                System.out.println(originalNumber
                        + " is not a Harshad Number");
            }
        } else {
            System.out.println("Enter a positive number.");
        }

        input.close();
    }
}