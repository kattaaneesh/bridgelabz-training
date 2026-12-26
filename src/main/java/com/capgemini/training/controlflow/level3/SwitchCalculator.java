package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class SwitchCalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get two numbers
        System.out.print("Enter first number: ");
        double first = input.nextDouble();

        System.out.print("Enter second number: ");
        double second = input.nextDouble();

        // Get operator
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform operation using switch
        switch (op) {
            case "+":
                double addition = first + second;
                System.out.println("Result = " + addition);
                break;

            case "-":
                double subtraction = first - second;
                System.out.println("Result = " + subtraction);
                break;

            case "*":
                double multiplication = first * second;
                System.out.println("Result = " + multiplication);
                break;

            case "/":
                // Check division by zero
                if (second != 0) {
                    double division = first / second;
                    System.out.println("Result = " + division);
                } else {
                    System.out.println("Cannot divide by zero.");
                }
                break;

            default:
                System.out.println("Invalid Operator");
        }

        input.close();
    }
}