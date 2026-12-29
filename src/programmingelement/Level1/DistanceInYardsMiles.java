
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class DistanceInYardsMiles {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double feetPerYard = 3;
        double yardsPerMile = 1760;

        System.out.print("Enter distance in feet: ");
        double distanceInFeet = input.nextDouble();

        double distanceInYards = distanceInFeet / feetPerYard;
        double distanceInMiles = distanceInYards / yardsPerMile;

        System.out.println("Distance in yards is " + distanceInYards);
        System.out.println("Distance in miles is " + distanceInMiles);

        input.close();
    }
}
