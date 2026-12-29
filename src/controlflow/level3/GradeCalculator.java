package com.capgemini.training.controlflow.level3;
import java.util.Scanner;

public class GradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object
        Scanner input = new Scanner(System.in);

        // Get marks for three subjects
        System.out.print("Enter Physics marks: ");
        double physics = input.nextDouble();

        System.out.print("Enter Chemistry marks: ");
        double chemistry = input.nextDouble();

        System.out.print("Enter Mathematics marks: ");
        double mathematics = input.nextDouble();

        // Calculate average marks
        double averageMark =
                (physics + chemistry + mathematics) / 3.0;

        // Initialize grade and remarks
        String grade;
        String remarks;

        // Check marks and assign grade
        if (averageMark >= 80) {
            grade = "A";
            remarks = "Level 4";
        } else if (averageMark >= 70) {
            grade = "B";
            remarks = "Level 3";
        } else if (averageMark >= 60) {
            grade = "C";
            remarks = "Level 2";
        } else if (averageMark >= 50) {
            grade = "D";
            remarks = "Level 1";
        } else if (averageMark >= 40) {
            grade = "E";
            remarks = "Level 1 -";
        } else {
            grade = "R";
            remarks = "Remedial standards";
        }

        // Display average, grade and remarks
        System.out.println("Average Mark = " + averageMark);
        System.out.println("Grade = " + grade);
        System.out.println("Remarks = " + remarks);

        input.close();
    }
}