package arrays.Level2;
import java.util.Scanner;

public class BMICalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of people: ");
        int n = sc.nextInt();

        double[] weight = new double[n];
        double[] height = new double[n];
        double[] bmi = new double[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter weight in kg: ");
            weight[i] = sc.nextDouble();

            System.out.print("Enter height in metres: ");
            height[i] = sc.nextDouble();

            if (weight[i] <= 0 || height[i] <= 0) {
                System.out.println("Invalid input");
                sc.close();
                return;
            }

            bmi[i] = weight[i] / (height[i] * height[i]);
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("Person %d BMI: %.2f%n", i + 1, bmi[i]);

            if (bmi[i] < 18.5) {
                System.out.println("Underweight");
            } else if (bmi[i] < 25) {
                System.out.println("Normal weight");
            } else if (bmi[i] < 40) {
                System.out.println("Overweight");
            } else {
                System.out.println("Obese");
            }
        }

        sc.close();
    }
}