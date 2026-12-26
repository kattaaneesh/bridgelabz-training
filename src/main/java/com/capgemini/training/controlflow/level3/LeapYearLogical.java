package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class LeapYearLogical {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get year from user
        System.out.print("Enter year: ");
        int year = input.nextInt();

        // Check Gregorian calendar and leap year conditions
        if (year >= 1582 &&
                (year % 400 == 0 ||
                (year % 4 == 0 && year % 100 != 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        input.close();
    }
}