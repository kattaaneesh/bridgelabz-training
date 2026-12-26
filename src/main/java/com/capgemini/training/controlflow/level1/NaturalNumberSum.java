package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NaturalNumberSum {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check natural number and calculate sum
        if (number > 0) {
            int sum = number * (number + 1) / 2;
            System.out.println("The sum of " + number
                    + " natural numbers is " + sum);
        } else {
            System.out.println("The number " + number
                    + " is not a natural number");
        }

        input.close();
    }
}