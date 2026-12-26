package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class MultiplicationTable {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Display multiplication table from 6 to 9
        for (int counter = 6; counter <= 9; counter++) {
            int result = number * counter;
            System.out.println(number + " * " + counter
                    + " = " + result);
        }

        input.close();
    }
}