package com.capgemini.training.controlflow.level3;

public class DayOfWeek {
    public static void main(String[] args) {
        // Check command-line arguments
        if (args.length != 3) {
            System.out.println("Usage: DayOfWeek month day year");
            return;
        }

        // Get month, day and year from command line
        int month = Integer.parseInt(args[0]);
        int day = Integer.parseInt(args[1]);
        int year = Integer.parseInt(args[2]);

        // Validate date values
        if (month < 1 || month > 12 ||
                day < 1 || day > 31 || year < 1) {
            System.out.println("Invalid date.");
            return;
        }

        // Calculate adjusted year
        int y0 = year - (14 - month) / 12;

        // Calculate year value
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;

        // Calculate adjusted month
        int m0 = month + 12 * ((14 - month) / 12) - 2;

        // Calculate day of the week
        int dayOfWeek = (day + x + 31 * m0 / 12) % 7;

        // Display day number
        System.out.println("Day of the week = " + dayOfWeek);
    }
}