
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class KilometerToMilesInput {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kilometers;
        double milesPerKilometer = 1.6;

        System.out.print("Enter distance in kilometers: ");
        kilometers = input.nextDouble();

        double miles = kilometers / milesPerKilometer;

        System.out.println("The total miles is " + miles
                + " mile for the given " + kilometers + " km");

        input.close();
    }
}
