package com.capgemini.training.controlflow.level2;
import java.util.Scanner;

public class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get salary and years of service
        System.out.print("Enter salary: ");
        double salary = input.nextDouble();

        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Calculate bonus
        double bonus = 0.0;

        if (yearsOfService > 5) {
            bonus = salary * 0.05;
        }

        // Display bonus
        System.out.println("Employee bonus = " + bonus);

        input.close();
    }
}