
package com.capgemini.training.programmingelement.level2;

import java.util.Scanner;

public class IntOperation {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Enter a: ");
        int a = input.nextInt();

        System.out.print("Enter b: ");
        int b = input.nextInt();

        System.out.print("Enter c: ");
        int c = input.nextInt();

        int result1 = a + b * c;
        int result2 = a * b + c;

        if (b != 0) {
            int result3 = c + a / b;
            int result4 = a % b + c;

            System.out.println("The results of Int Operations are "
                    + result1 + ", " + result2 + ", "
                    + result3 + " and " + result4);
        } else {
            System.out.println("Division and modulus by zero are not possible");
            System.out.println("First two results: "
                    + result1 + ", " + result2);
        }

        input.close();
    }
}
