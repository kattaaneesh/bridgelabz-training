package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class ForCountdown {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int number = input.nextInt();

        // Print countdown using for loop
        for (int counter = number; counter >= 1; counter--) {
            System.out.println(counter);
        }

        input.close();
    }
}