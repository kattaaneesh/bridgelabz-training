
package com.capgemini.training.programmingelement.level1;

public class CalculateAverage {
    public static void main(String[] args) {
        int mathsMarks = 94;
        int physicsMarks = 95;
        int chemistryMarks = 96;
        int totalSubjects = 3;

        double averageMarks =
                (mathsMarks + physicsMarks + chemistryMarks)
                / (double) totalSubjects;

        System.out.println("Sam's average mark in PCM is " + averageMarks);
    }
}
