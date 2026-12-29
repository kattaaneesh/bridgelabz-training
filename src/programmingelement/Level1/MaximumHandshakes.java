
package com.capgemini.training.programmingelement.level1;

import java.util.Scanner;

public class MaximumHandshakes {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter number of students: ");
        int numberOfStudents = input.nextInt();

        long maximumHandshakes =
                (long) numberOfStudents * (numberOfStudents - 1) / 2;

        System.out.println("Maximum number of handshakes is "
                + maximumHandshakes);

        input.close();
    }
}
