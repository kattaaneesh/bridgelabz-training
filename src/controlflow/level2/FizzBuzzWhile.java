package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get positive number
        System.out.print("Enter a positive number: ");
        int number = input.nextInt();

        // Check positive number
        if (number > 0) {
            // Run FizzBuzz using while loop
            int counter = 1;

            while (counter <= number) {
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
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