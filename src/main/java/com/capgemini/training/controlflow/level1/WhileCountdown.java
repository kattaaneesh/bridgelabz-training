package com.capgemini.training.controlflow.level1;
import java.util.Scanner;

public class WhileCountdown {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get countdown starting number
        System.out.print("Enter countdown number: ");
        int counter = input.nextInt();

        // Print countdown using while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        input.close();
    }
}