package methods.Level2;


import java.util.Scanner;
public class TeamBMI {

    static double calculateBMI(double weight, double heightCm) {
        double heightMeters = heightCm / 100;
        return weight / (heightMeters * heightMeters);
    }

    static String findStatus(double bmi) {
        if (bmi < 18.5)
            return "Underweight";
        else if (bmi < 25)
            return "Normal";
        else if (bmi < 30)
            return "Overweight";
        else
            return "Obese";
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double[][] people = new double[10][3];

        for (int i = 0; i < people.length; i++) {
            System.out.println("Person " + (i + 1));

            System.out.print("Enter weight in kg: ");
            people[i][0] = sc.nextDouble();

            System.out.print("Enter height in cm: ");
            people[i][1] = sc.nextDouble();

            if (people[i][0] <= 0 || people[i][1] <= 0) {
                System.out.println("Invalid measurement");
                sc.close();
                return;
            }

            people[i][2] = calculateBMI(
                    people[i][0], people[i][1]);
        }

        System.out.println("\nWeight\tHeight\tBMI\tStatus");

        for (int i = 0; i < people.length; i++) {
            System.out.printf("%.2f\t%.2f\t%.2f\t%s%n",
                    people[i][0], people[i][1], people[i][2],
                    findStatus(people[i][2]));
        }

        sc.close();
    }
}