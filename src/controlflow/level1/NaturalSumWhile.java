package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class NaturalSumWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check natural number
        if (number > 0) {
            // Calculate sum using while loop
            int sum = 0;
            int counter = 1;

            while (counter <= number) {
                sum += counter;
                counter++;
            }

            // Calculate sum using formula
            int formulaSum = number * (number + 1) / 2;

            // Compare both results
            System.out.println("While loop sum = " + sum);
            System.out.println("Formula sum = " + formulaSum);
            System.out.println("Both results are equal? "
                    + (sum == formulaSum));
        } else {
            System.out.println("Not a natural number");
        }

        input.close();
    }
}