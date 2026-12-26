
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class PoundsToKilograms {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double kilogramsPerPound = 1.0 / 2.2;

        System.out.print("Enter weight in pounds: ");
        double weight = input.nextDouble();

        double weightInKg = weight * kilogramsPerPound;

        System.out.println("The weight of the person in pound is "
                + weight + " and in kg is " + weightInKg);

        input.close();
    }
}
