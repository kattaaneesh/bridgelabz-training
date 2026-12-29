package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get weight and height from user
        System.out.print("Enter weight in kg: ");
        double weight = input.nextDouble();

        System.out.print("Enter height in cm: ");
        double heightInCm = input.nextDouble();

        // Convert height from centimeters to meters
        double heightInMeters = heightInCm / 100.0;

        // Validate input and calculate BMI
        if (weight > 0 && heightInMeters > 0) {
            double bmi = weight /
                    (heightInMeters * heightInMeters);

            // Determine weight status
            String status;

            if (bmi <= 18.4) {
                status = "Underweight";
            } else if (bmi < 25.0) {
                status = "Normal";
            } else if (bmi < 40.0) {
                status = "Overweight";
            } else {
                status = "Obese";
            }

            // Display BMI and status
            System.out.println("BMI = " + bmi);
            System.out.println("Weight Status = " + status);
        } else {
            System.out.println("Enter valid weight and height.");
        }

        input.close();
    }
}