
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class SquareSide {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter perimeter of square: ");
        double perimeter = input.nextDouble();

        double sides = 4;
        double side = perimeter / sides;

        System.out.println("The length of the side is " + side
                + " whose perimeter is " + perimeter);

        input.close();
    }
}
