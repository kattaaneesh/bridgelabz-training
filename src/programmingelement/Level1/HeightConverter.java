
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class HeightConverter {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double centimetersPerInch = 2.54;
        int inchesPerFoot = 12;

        System.out.print("Enter your height in centimeters: ");
        double height = input.nextDouble();

        double totalInches = height / centimetersPerInch;
        int feet = (int) (totalInches / inchesPerFoot);
        double inches = totalInches % inchesPerFoot;

        System.out.println("Your Height in cm is " + height
                + " while in feet is " + feet
                + " and inches is " + inches);

        input.close();
    }
}
