package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class OddEvenNumbers {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check natural number
        if (number > 0) {
            // Display odd and even numbers
            for (int counter = 1; counter <= number; counter++) {
                if (counter % 2 == 0) {
                    System.out.println(counter + " is even");
                } else {
                    System.out.println(counter + " is odd");
                }
            }
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}