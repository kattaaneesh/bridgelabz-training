
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class TriangleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double centimetersPerInch = 2.54;

        System.out.print("Enter base in inches: ");
        double base = input.nextDouble();

        System.out.print("Enter height in inches: ");
        double height = input.nextDouble();

        double areaSquareInches = 0.5 * base * height;
        double areaSquareCentimeters =
                areaSquareInches * Math.pow(centimetersPerInch, 2);

        System.out.println("Triangle area in square inches is "
                + areaSquareInches);
        System.out.println("Triangle area in square centimeters is "
                + areaSquareCentimeters);

        input.close();
    }
}
