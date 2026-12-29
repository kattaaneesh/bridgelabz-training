package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class SmallestOfThree {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get three numbers
        System.out.print("Enter three numbers: ");
        int number1 = input.nextInt();
        int number2 = input.nextInt();
        int number3 = input.nextInt();

        // Check whether first number is smallest
        boolean isFirstSmallest =
                number1 < number2 && number1 < number3;

        // Display result
        System.out.println("Is the first number the smallest? "
                + isFirstSmallest);

        input.close();
    }
}