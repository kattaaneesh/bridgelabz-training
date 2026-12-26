
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class AthleteRounds {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double requiredDistance = 5000;

        System.out.print("Enter first side in meters: ");
        double side1 = input.nextDouble();

        System.out.print("Enter second side in meters: ");
        double side2 = input.nextDouble();

        System.out.print("Enter third side in meters: ");
        double side3 = input.nextDouble();

        double perimeter = side1 + side2 + side3;
        double rounds = requiredDistance / perimeter;

        System.out.println("The total number of rounds the athlete "
                + "will run is " + rounds + " to complete 5 km");

        input.close();
    }
}
